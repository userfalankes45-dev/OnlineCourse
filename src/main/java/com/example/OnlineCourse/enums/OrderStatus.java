package com.example.OnlineCourse.enums;

public enum OrderStatus {


                        // Yeni yaradilib
    NEW,
                         // Istifadeci sifarisi tesdiqleyib
    CONFIRMED,
                         // Odenis gozlenilir
    PAYMENT_PENDING,
                        // Odenis ugursuz olub
    PAYMENT_FAILED,
                        // Odenis tamamlanib
    PAID,
                         // Admin terefinden yoxlanilir
    UNDER_REVIEW,
                        // Hazirlanir
    PROCESSING,
                        // Kursa qeydiyyat edilir
    ENROLLING,
                        // Aktivdir
    ACTIVE,
                         // Istifadeci kursa qosulub
    ENROLLED,
                         // Gonderilib
    SHIPPED,
                          // Catdirilib
    DELIVERED,
                        // Tamamlanib
    COMPLETED,
                             // Istifadeci terefinden legv edilib
    CANCELLED,
    // Admin terefinden reject edilib
    REJECTED,
    // Vaxti bitib
    EXPIRED,
    // Refund prosesi gedir
    REFUND_PENDING,
    // Pul geri qaytarilib
    REFUNDED,
    // Muveqqeti saxlanilib
    ON_HOLD,
    // Arxivlenib
    ARCHIVED
}
