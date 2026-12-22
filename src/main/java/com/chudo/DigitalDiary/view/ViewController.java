package com.chudo.DigitalDiary.view;

import com.chudo.DigitalDiary.entity.UserEntity;
import com.chudo.DigitalDiary.model.Role;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/view")
public class ViewController {
    @GetMapping("/students/create")
    public String createNewStudentPage(){
        return "studentCreatePage";
    }

    @GetMapping("/students/all")
    public String showAllStudentsData(){
        return "allStudentsPage";
    }

    @GetMapping("/students/{id}")
    public String showAStudentsDataById(){
        return "studentInfoPage";
    }

    @GetMapping("/menu")
    public String showMenu(){
        return "menu";
    }

    @GetMapping("/home")
    public String showMainPage(){
        return "mainPage";
    }

    @GetMapping("/schedule")
    public String showSchedule(){
        return "schedulePage";
    }

    @GetMapping("/user/info")
    public String showUserInfo(Authentication authentication){
        UserEntity user = (UserEntity) authentication.getPrincipal();
        if (user.getRole() == Role.TEACHER) return "teacherProfileInfoPage";
        else if (user.getRole() == Role.PARENT) return "parentProfileInfoPage";
        else if (user.getRole() == Role.STUDENT) return "studentProfileInfoPage";
        else return "errorPage";
    }
}
