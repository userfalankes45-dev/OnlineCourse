package com.example.OnlineCourse.services.Impl;

import com.example.OnlineCourse.dtos.payment.PaymentDashboardDto;
import com.example.OnlineCourse.dtos.payment.PaymentFilterDto;
import com.example.OnlineCourse.dtos.payment.PaymentPeriodStatsDto;
import com.example.OnlineCourse.dtos.payment.PaymentStatsDto;
import com.example.OnlineCourse.models.Payment;
import com.example.OnlineCourse.repository.PaymentRepository;
import com.example.OnlineCourse.services.PaymentService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {
    private final PaymentRepository paymentRepository;
    private final ModelMapper modelMapper;


    @Override
    public List<PaymentDashboardDto> getPayments() {
        List<Payment> payments=paymentRepository.findAll();
        if (payments.isEmpty()) {
            return List.of();
        }
        return payments.stream()
                .map(payment -> modelMapper.map(payment, PaymentDashboardDto.class))
                .toList();

    }

    @Override
    public PaymentStatsDto getPaymentStats() {

        try {
            List<Payment> payments = paymentRepository.findAll();

            BigDecimal totalIncome = payments.stream()
                    .filter(p -> p.getStatus().equals("Uğurlu"))
                    .map(Payment::getAmount)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);

            // VIP sebetinden (planlarindan) alinan odenisler
            BigDecimal vipSales = payments.stream()
                    .filter(p -> p.getStatus().equals("Uğurlu") && p.getType().equals("VIP"))
                    .map(Payment::getAmount)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);

            // Magazadan (mehsul sebetinden) alinan odenisler
            BigDecimal productSales = payments.stream()
                    .filter(p -> p.getStatus().equals("Uğurlu") && p.getType().equals("Məhsul"))
                    .map(Payment::getAmount)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);

            BigDecimal failedPayments = payments.stream()
                    .filter(p -> p.getStatus().equals("Uğursuz"))
                    .map(Payment::getAmount)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);

            long vipSaleCount = payments.stream()
                    .filter(p -> p.getStatus().equals("Uğurlu") && p.getType().equals("VIP"))
                    .count();

            long productSaleCount = payments.stream()
                    .filter(p -> p.getStatus().equals("Uğurlu") && p.getType().equals("Məhsul"))
                    .count();

            PaymentStatsDto paymentStats = new PaymentStatsDto();
            paymentStats.setTotalIncome(totalIncome);
            paymentStats.setVipSales(vipSales);
            paymentStats.setProductSales(productSales);
            paymentStats.setFailedPayments(failedPayments);
            paymentStats.setVipSaleCount((int) vipSaleCount);
            paymentStats.setProductSaleCount((int) productSaleCount);
            return paymentStats;
        } catch (Exception e) {
            e.printStackTrace();
            return new PaymentStatsDto();
        }
    }

    private static final String[] AZ_MONTHS = {
            "Yan", "Fev", "Mar", "Apr", "May", "İyun", "İyul", "Avq", "Sen", "Okt", "Noy", "Dek"
    };

    @Override
    public List<PaymentPeriodStatsDto> getMonthlyStats() {
        try {
            List<Payment> successfulPayments = paymentRepository.findAll().stream()
                    .filter(p -> p.getStatus().equals("Uğurlu"))
                    .toList();

            YearMonth currentMonth = YearMonth.now();
            // son 6 ay ucun bos xetti (data olmasa da 0 gorunsun deye) hazirlayiriq
            Map<YearMonth, PaymentPeriodStatsDto> monthMap = new LinkedHashMap<>();
            for (int i = 5; i >= 0; i--) {
                YearMonth ym = currentMonth.minusMonths(i);
                String label = AZ_MONTHS[ym.getMonthValue() - 1] + " " + ym.getYear();
                monthMap.put(ym, new PaymentPeriodStatsDto(label, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO));
            }

            for (Payment p : successfulPayments) {
                YearMonth ym = YearMonth.from(p.getDate());
                PaymentPeriodStatsDto stats = monthMap.get(ym);
                if (stats == null) {
                    continue; // son 6 aydan kenar
                }
                if (p.getType().equals("VIP")) {
                    stats.setVipTotal(stats.getVipTotal().add(p.getAmount()));
                } else if (p.getType().equals("Məhsul")) {
                    stats.setProductTotal(stats.getProductTotal().add(p.getAmount()));
                }
                stats.setTotal(stats.getVipTotal().add(stats.getProductTotal()));
            }

            return List.copyOf(monthMap.values());
        } catch (Exception e) {
            e.printStackTrace();
            return List.of();
        }
    }

    @Override
    public List<PaymentPeriodStatsDto> getYearlyStats() {
        try {
            List<Payment> successfulPayments = paymentRepository.findAll().stream()
                    .filter(p -> p.getStatus().equals("Uğurlu"))
                    .toList();

            Map<Integer, PaymentPeriodStatsDto> yearMap = new LinkedHashMap<>();
            for (Payment p : successfulPayments) {
                int year = p.getDate().getYear();
                PaymentPeriodStatsDto stats = yearMap.computeIfAbsent(year,
                        y -> new PaymentPeriodStatsDto(String.valueOf(y), BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO));
                if (p.getType().equals("VIP")) {
                    stats.setVipTotal(stats.getVipTotal().add(p.getAmount()));
                } else if (p.getType().equals("Məhsul")) {
                    stats.setProductTotal(stats.getProductTotal().add(p.getAmount()));
                }
                stats.setTotal(stats.getVipTotal().add(stats.getProductTotal()));
            }

            return yearMap.values().stream()
                    .sorted(Comparator.comparing(PaymentPeriodStatsDto::getLabel))
                    .collect(Collectors.toList());
        } catch (Exception e) {
            e.printStackTrace();
            return List.of();
        }
    }


    @Override
    public List<PaymentDashboardDto> filterPayments(PaymentFilterDto paymentFilter) {
        try {
            List<Payment> payments = paymentRepository.findAll();

            return payments.stream()
                    .filter(p -> paymentFilter.getSearch() == null ||
                            p.getTransactionId().contains(paymentFilter.getSearch()) ||
                            p.getStudentName().contains(paymentFilter.getSearch()))
                    .filter(p -> paymentFilter.getType() == null ||
                            paymentFilter.getType().isEmpty() ||
                            p.getType().equals(paymentFilter.getType()))
                    .filter(p -> paymentFilter.getStatus() == null ||
                            paymentFilter.getStatus().isEmpty() ||
                            p.getStatus().equals(paymentFilter.getStatus()))
                    .filter(p -> paymentFilter.getDate() == null ||
                            p.getDate().toLocalDate().equals(paymentFilter.getDate()))
                    .map(payment -> modelMapper.map(payment, PaymentDashboardDto.class))
                    .toList();
        } catch (Exception e) {
            e.printStackTrace();
            return List.of();
        }
    }


    @Override
    public boolean deletePayment(Long id) {
        try {
            paymentRepository.deleteById(id);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public void createPayment(Long studentId, String studentName, String studentEmail, String itemName, String type, BigDecimal amount) {

        Payment payment = new Payment();
        payment.setTransactionId("TXN-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        payment.setStudentId(studentId);
        payment.setStudentName(studentName);
        payment.setStudentEmail(studentEmail);
        payment.setCourseName(itemName);
        payment.setType(type);
        payment.setAmount(amount);
        payment.setDate(LocalDateTime.now());
        payment.setStatus("Uğurlu");
        payment.setActive(true);
        paymentRepository.save(payment);
    }
}