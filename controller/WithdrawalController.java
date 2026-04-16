package com.Ss8.Ex3.controller;

import com.Ss8.Ex3.dto.WithdrawRequestDto;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/transaction")
public class WithdrawalController {


    @GetMapping("/withdraw")
    public String showWithdrawForm(Model model) {
        model.addAttribute("withdrawRequest", new WithdrawRequestDto());
        return "withdraw-form";
    }


    @PostMapping("/withdraw")
    public String processWithdraw(
            @Valid @ModelAttribute("withdrawRequest") WithdrawRequestDto withdrawRequest,
            BindingResult bindingResult,
            Model model
    ) {
        if (bindingResult.hasErrors()) {
            return "withdraw-form";
        }

        return "redirect:/transaction/success";
    }
}