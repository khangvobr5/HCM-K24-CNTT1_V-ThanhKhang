package com.example.canteenwallet.controller;

import com.example.canteenwallet.service.WalletService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/wallet")
public class WalletController {

    @Autowired
    private WalletService walletService;

    @GetMapping("/transfer")
    public String transferMoney(
            @RequestParam Long fromId,
            @RequestParam Long toId,
            @RequestParam BigDecimal amount
    ) {

        walletService.transferMoney(fromId, toId, amount);

        return "Transfer success";
    }
}