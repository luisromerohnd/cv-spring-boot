package com.devtalles.tu_cv_spring_.boot.tuCV.controller;

import com.devtalles.tu_cv_spring_.boot.tuCV.model.CvData;
import com.devtalles.tu_cv_spring_.boot.tuCV.service.CvInitializationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ExtendedModelMap;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequiredArgsConstructor
public class LandingController {

    private final CvInitializationService cvInitializationService;

    @GetMapping("/")
    public String redirectToFrom() {
        return "redirect:/cv-form";
    }

    @GetMapping("/cv-form")
    public String showFormCV(Model model) {
        CvData cvData = cvInitializationService.initilizeCvData();
        model.addAttribute("cvData", cvData);
        return "cv-form";
    }

    @PostMapping("/generate-cv")
    public String generatedCv(@ModelAttribute CvData cvData, RedirectAttributes redirectAttributes) {
        redirectAttributes.addFlashAttribute("cvData", cvData);
        return "redirect:cv-display";
    }

    @GetMapping("/cv-display")
    public String displayCv(CvData cvData, Model model) {
        if(cvData.getPersonalDetails() == null){
            cvData = cvInitializationService.initilizeCvData();
        }

        model.addAttribute("cvData", cvData);

        return "index";
    }
}
