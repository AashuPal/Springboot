package in.aashu.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;
@RestController
public class MvcControllers {

    @GetMapping("/msg")
    public ModelAndView getMsg(@RequestParam String name){
        String s=" Hi "+name+" Good morning";
        ModelAndView view = new ModelAndView();
        view.addObject("msg",s);
        view.setViewName("index");

        return view;

    }
//    @GetMapping("/nam")
//    public String name(@RequestParam String name){
//        return "Hi "+name;
//    }
}
