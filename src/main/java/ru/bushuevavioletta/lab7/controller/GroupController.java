package ru.bushuevavioletta.lab7.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.view.RedirectView;
import ru.bushuevavioletta.lab7.dao.StudyGroupRepository;
import ru.bushuevavioletta.lab7.entity.StudyGroup;
import java.util.Optional;

@Slf4j
@RestController
public class GroupController {

    private final StudyGroupRepository studyGroupRepository;

    @Autowired
    public GroupController(StudyGroupRepository studyGroupRepository) {
        this.studyGroupRepository = studyGroupRepository;
    }

    @GetMapping("/groups")
    public ModelAndView getAllGroups(){
        ModelAndView mav = new ModelAndView("list-groups");
        mav.addObject("groups", studyGroupRepository.findAll());
        return mav;
    }

    @GetMapping("/addGroupForm")
    public ModelAndView addGroupForm(){
        ModelAndView mav = new ModelAndView("add-group-form");
        StudyGroup group = new StudyGroup();
        mav.addObject("group", group);
        return mav;
    }

    @PostMapping("/saveGroup")
    public RedirectView saveGroup(@ModelAttribute StudyGroup group){
        studyGroupRepository.save(group);
        return new RedirectView("groups");
    }

    @GetMapping("/showGroupUpdateForm")
    public ModelAndView showGroupUpdateForm(@RequestParam Long groupId){
        ModelAndView mav = new ModelAndView("add-group-form");
        Optional<StudyGroup> optionalGroup = studyGroupRepository.findById(groupId);
        StudyGroup group = new StudyGroup();
        if(optionalGroup.isPresent()){
            group = optionalGroup.get();
        }
        mav.addObject("group", group);
        return mav;
    }

    @GetMapping("/deleteGroup")
    public RedirectView deleteGroup(@RequestParam Long groupId, ModelAndView model){
        studyGroupRepository.deleteById(groupId);
        return new RedirectView("groups");
    }
}
