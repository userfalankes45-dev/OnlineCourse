package com.example.OnlineCourse.controllers.dashboard;

import com.example.OnlineCourse.dtos.message.MessageDashboardDto;
import com.example.OnlineCourse.services.MessageService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/dashboard/messages")
@RequiredArgsConstructor
public class MessageAdminController {

    private final MessageService messageService;

    @GetMapping
    public String messageAdmin(@RequestParam(required = false)String tab,
                               @RequestParam(required = false)Long id, Model model){
        List<MessageDashboardDto> messages;
        if("unread".equals(tab)){
            messages = messageService.getUnreadMessages();
        } else if ("archived".equals(tab)){
            messages = messageService.getArchivedMessages();
        } else {
            messages = messageService.getAllMessages();
        }

        model.addAttribute("messages", messages);
        model.addAttribute("activeTab", tab == null ? "all" : tab);
        model.addAttribute("unreadCount", messageService.countUnread());

        MessageDashboardDto selectedMessage = null;
        if(id != null){
            selectedMessage = messageService.getMessageById(id);
        } else if(!messages.isEmpty()){
            selectedMessage = messageService.getMessageById(messages.get(0).getId());
        }
        model.addAttribute("selectedMessage", selectedMessage);

        return "admin/message/index.html";
    }
    @PostMapping("/reply")
    public String reply(@RequestParam Long id, @RequestParam String reply){
        messageService.replyMessage(id, reply);
        return "redirect:/dashboard/messages?id=" + id;
    }
    @GetMapping("/archive/{id}")
    public String archiveMessage(@PathVariable Long id){
        messageService.archiveMessage(id);
        return "redirect:/dashboard/messages";
    }
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id){
        messageService.deleteMessage(id);
        return "redirect:/dashboard/messages";
    }
}
