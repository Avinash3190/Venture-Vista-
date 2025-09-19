package com.example.Venture.Vita.Services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import com.example.Venture.Vita.Entity.SendMessage;
import com.example.Venture.Vita.Repository.SendMessageRepository;

@Service
public class SendMessageService {

	@Autowired
	private SendMessageRepository  sendMessageRepository;
	
// create SendMessage	
	public SendMessage saveRequest(SendMessage sendMessage)  {
		
		SendMessage request = new SendMessage();
		
		request.setEmail(sendMessage.getEmail());
		request.setName(sendMessage.getName());
		request.setPhone(sendMessage.getPhone());
		request.setSubject(sendMessage.getSubject());
		request.setMessage(sendMessage.getMessage());
		request.setStatus("Pending");
		return sendMessageRepository.save(request);
	}
	
	// Get All SedMessage 
	
	public List<SendMessage> getAllSendMessage() {
		return sendMessageRepository.findAll();
	}
	
	// get Status completed
	
	public SendMessage StatusUpdate(Long id ,String status) {
		  Optional<SendMessage> optional = sendMessageRepository.findById(id);
		  if(optional.isPresent()) {
			  SendMessage request = optional.get();
			  request.setStatus(status.toUpperCase()); // "APPROVED", "REJECTED", "PENDING" etc.
			  return sendMessageRepository.save(request);
			  
		  }
		  throw new RuntimeException("Request not found");
	}
	
	// Delete SendMessage 
	public SendMessage deleteSendMessage(Long id) {
	    return sendMessageRepository.findById(id)
	            .map(sendMessage -> {
	                sendMessageRepository.delete(sendMessage);
	                return sendMessage;
	            })
	            .orElseThrow(() -> new RuntimeException("SendMessage with ID " + id + " not found."));
	}

	
	
}

