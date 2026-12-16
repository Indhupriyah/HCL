package com.campusloop.controller;

import com.campusloop.dto.*;
import com.campusloop.service.PurchaseService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class PurchaseController {

    private final PurchaseService purchaseService;

    public PurchaseController(PurchaseService purchaseService) {
        this.purchaseService = purchaseService;
    }

    @PostMapping("/requests")
    public ResponseEntity<PurchaseRequestResponse> sendRequest(
            @Valid @RequestBody PurchaseRequestDTO request,
            Authentication authentication) {

        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(purchaseService.sendRequest(
                request, authentication.getName()
            ));
    }

    @GetMapping("/requests/outgoing")
    public List<PurchaseRequestResponse> getOutgoingRequests(
            Authentication authentication) {

        return purchaseService.getOutgoingRequests(
            authentication.getName()
        );
    }

    @GetMapping("/requests/incoming")
    public List<PurchaseRequestResponse> getIncomingRequests(
            Authentication authentication) {

        return purchaseService.getIncomingRequests(
            authentication.getName()
        );
    }

    @PostMapping("/requests/{id}/accept")
    public ExchangeResponse acceptRequest(
            @PathVariable Long id,
            Authentication authentication) {

        return purchaseService.acceptRequest(
            id, authentication.getName()
        );
    }

    @PostMapping("/requests/{id}/reject")
    public PurchaseRequestResponse rejectRequest(
            @PathVariable Long id,
            Authentication authentication) {

        return purchaseService.rejectRequest(
            id, authentication.getName()
        );
    }

    @PostMapping("/requests/{id}/cancel")
    public PurchaseRequestResponse cancelRequest(
            @PathVariable Long id,
            Authentication authentication) {

        return purchaseService.cancelRequest(
            id, authentication.getName()
        );
    }

    @GetMapping("/exchanges/my")
    public List<ExchangeResponse> getMyExchanges(
            Authentication authentication) {

        return purchaseService.getMyExchanges(
            authentication.getName()
        );
    }

    @GetMapping("/exchanges/{id}")
    public ExchangeResponse getExchange(
            @PathVariable Long id,
            Authentication authentication) {

        return purchaseService.getExchange(
            id, authentication.getName()
        );
    }

    @PostMapping("/exchanges/{id}/confirm")
    public ExchangeResponse confirmExchange(
            @PathVariable Long id,
            Authentication authentication) {

        return purchaseService.confirmExchange(
            id, authentication.getName()
        );
    }
}
