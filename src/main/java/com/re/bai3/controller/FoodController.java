package com.re.bai3.controller;

import com.re.bai3.model.Food;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.File;
import java.io.IOException;

import com.re.bai3.service.FoodService;
import org.springframework.beans.factory.annotation.Autowired;

@Controller
@RequestMapping("/food")
public class FoodController {
    private static final String UPLOAD_DIR = "/tmp/RikkeiFood_Temp/"; // do em dùng Macbook không có ổ C nên em thay C:/ thành tmp/

    private final FoodService foodService;

    @Autowired
    public FoodController(FoodService foodService) {
        this.foodService = foodService;
    }

    @GetMapping("/add")
    public String showAddFoodForm(Model model) {
        model.addAttribute("food", new Food());
        return "add-food";
    }

    @PostMapping("/add")
    public String addFood(@ModelAttribute("food") Food food, 
                          @RequestParam("image") MultipartFile file, 
                          Model model) throws IOException {
        
        if (file == null || file.isEmpty()){
            model.addAttribute("error", "Vui lòng đính kèm hình ảnh đại diện cho món ăn!");
            return "add-food";
        }

        String fileContentType = file.getContentType();
        if (fileContentType == null || !fileContentType.startsWith("image/")) {
            model.addAttribute("error", "Chỉ chấp nhận file định dạng hình ảnh (jpg, png, v.v...)!");
            return "add-food";
        }

        if (food.getPrice() == null || food.getPrice() < 0) {
            model.addAttribute("error", "Giá tiền không hợp lệ (Bắt buộc phải lớn hơn hoặc bằng 0)!");
            return "add-food";
        }

        File uploadDir = new File(UPLOAD_DIR);
        if (!uploadDir.exists()) {
            uploadDir.mkdirs();
        }
        
        File dest = new File(UPLOAD_DIR + file.getOriginalFilename());
        file.transferTo(dest);
        
        food.setImageUrl("/tmp/RikkeiFood_Temp/" + file.getOriginalFilename());
        foodService.addFood(food);
        
        System.out.println("Đã thêm món mới: " + food.getName());
        System.out.println("Tổng số món trong danh sách: " + foodService.getAllFoods().size());

        model.addAttribute("success", "Thêm món ăn thành công!");
        model.addAttribute("food", new Food());
        
        return "add-food";
    }
}
