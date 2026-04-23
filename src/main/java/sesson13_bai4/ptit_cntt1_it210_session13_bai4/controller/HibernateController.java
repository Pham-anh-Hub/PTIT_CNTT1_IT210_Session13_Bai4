package sesson13_bai4.ptit_cntt1_it210_session13_bai4.controller;


import lombok.RequiredArgsConstructor;
import org.hibernate.Session;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import sesson13_bai4.ptit_cntt1_it210_session13_bai4.model.Medicine;
import sesson13_bai4.ptit_cntt1_it210_session13_bai4.service.MedicineService;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("medicine")
@RequiredArgsConstructor
public class HibernateController {
    private final MedicineService medicineService;

    @GetMapping("/list")
    public String getAllMedicine(
            Model model
    ){
        model.addAttribute("listMedicine", medicineService.findAll());
        return "home";
    }


}
