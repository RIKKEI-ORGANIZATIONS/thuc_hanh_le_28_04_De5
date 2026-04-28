package com.edupath.controller;

import com.edupath.model.Project;
import com.edupath.repository.ProjectRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("project")
public class ProjectController {
    @GetMapping("/list")
    public String list(Model model){
        model.addAttribute("projects", ProjectRepository.getAll());
        return "project-list";
    }
    @GetMapping("/add")
    public String add(Model model){
        model.addAttribute("project",new Project());
        return "project-form";
    }
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id,Model model){
        model.addAttribute("project",ProjectRepository.findById(id));
        return "project-form";
    }
    @PostMapping("/save")
    public String save(@ModelAttribute Project project,Model model){
        if(project.getProjectName()==null||project.getProjectName().length()<5){
            model.addAttribute("error","Tên >= StrartDate");
            return "project-form";
        }
        if(project.getStartDate() == null || project.getEndDate() == null){
            model.addAttribute("error","Không được để trống ngày");
            return "project-form";
        }

        if (project.getEndDate().isBefore(project.getStartDate())){
            model.addAttribute("error","EndDate >= StartDate");
            return "project-form";
        }
        if(project.getId()==null){
            ProjectRepository.add(project);
        }else {
            ProjectRepository.update(project);
        }
        return "redirect:/project/list";
    }
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") Long id){
        ProjectRepository.delete(id);
        return "redirect:/project/list";
    }
}
