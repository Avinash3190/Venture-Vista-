package com.example.Venture.Vita.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.Venture.Vita.Entity.SendMessage;
import com.example.Venture.Vita.Services.SendMessageService;

@RestController
@RequestMapping("/api/sendMessage")
public class SendMessageController {

    @Autowired
    private SendMessageService sendMessageService;

    // Create Send Message
    @PostMapping("/create")
    public ResponseEntity<SendMessage> createSendMessage(@RequestBody SendMessage sendMessage) {
        SendMessage saveRequest = sendMessageService.saveRequest(sendMessage);
        return ResponseEntity.ok(saveRequest);
    }

    // Get All Send Messages
    @GetMapping("/all")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<SendMessage>> getAllSendMessages() {
        return ResponseEntity.ok(sendMessageService.getAllSendMessage());
    }

    // Update Status (only ADMIN can do this)
    @PutMapping("/update-status/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<SendMessage> updateStatus(@PathVariable Long id, @RequestParam String status) {
        try {
            SendMessage updated = sendMessageService.StatusUpdate(id, status);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    //  Delete SendMessage by ID
    @DeleteMapping("/delete/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<SendMessage> deleteSendMessage(@PathVariable Long id) {
        try {
            SendMessage result = sendMessageService.deleteSendMessage(id);
            return ResponseEntity.ok(result);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
