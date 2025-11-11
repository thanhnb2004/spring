package com.vti.SocialNetwork.backend.controller;

import com.vti.SocialNetwork.backend.dto.FriendRequestDTO;
import com.vti.SocialNetwork.backend.service.ServiceInterface.IFriendRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping(value = "api/v1/friend-request")
@CrossOrigin("*")
public class FriendRequestController {


    @Autowired
    private IFriendRequestService frs;

    @PostMapping("/{receiverId}")
    public void sendFriendRequest(Principal principal, @PathVariable Integer receiverId) {
        frs.sendFriendRequest(principal.getName(), receiverId);
    }

    @PutMapping("/{requestId}/accept")
    public void acceptFriendRequest(@PathVariable Integer requestId){
        frs.acceptFriendRequest(requestId);
    }

    @PutMapping("/{requestId}/decline")
    public void declineFriendRequest(@PathVariable Integer requestId){
        frs.declineFriendRequest(requestId);
    }

    @GetMapping
    public ResponseEntity<?> getAllFriendRequests(Pageable pageable, Principal principal){
        Page<FriendRequestDTO> dtos = frs.getAllFriendRequestsByReceiverEmail(pageable, principal.getName());
        return new ResponseEntity<>(dtos, HttpStatus.OK);
    }
}
