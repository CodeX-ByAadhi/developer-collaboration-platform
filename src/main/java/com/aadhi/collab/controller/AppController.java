package com.aadhi.collab.controller;
import com.aadhi.collab.model.*; import com.aadhi.collab.repository.*; import org.springframework.stereotype.Controller; import org.springframework.ui.Model; import org.springframework.web.bind.annotation.*;
@Controller
public class AppController {
 private final ProjectRepository projects; private final TaskRepository tasks; private final TeamMemberRepository members;
 public AppController(ProjectRepository p, TaskRepository t, TeamMemberRepository m){this.projects=p;this.tasks=t;this.members=m;}
 @GetMapping("/") public String home(Model model){ model.addAttribute("projectCount",projects.count()); model.addAttribute("taskCount",tasks.count()); model.addAttribute("memberCount",members.count()); return "dashboard"; }
 @GetMapping("/projects") public String projects(Model model){ model.addAttribute("projects",projects.findAll()); model.addAttribute("project",new Project()); return "projects"; }
 @PostMapping("/projects") public String addProject(@ModelAttribute Project project){ projects.save(project); return "redirect:/projects"; }
 @GetMapping("/tasks") public String tasks(Model model){ model.addAttribute("tasks",tasks.findAll()); model.addAttribute("task",new Task()); return "tasks"; }
 @PostMapping("/tasks") public String addTask(@ModelAttribute Task task){ tasks.save(task); return "redirect:/tasks"; }
 @GetMapping("/team") public String team(Model model){ model.addAttribute("members",members.findAll()); model.addAttribute("member",new TeamMember()); return "team"; }
 @PostMapping("/team") public String addMember(@ModelAttribute TeamMember member){ members.save(member); return "redirect:/team"; }
 @GetMapping("/delete/project/{id}") public String delProject(@PathVariable Long id){projects.deleteById(id); return "redirect:/projects";}
 @GetMapping("/delete/task/{id}") public String delTask(@PathVariable Long id){tasks.deleteById(id); return "redirect:/tasks";}
 @GetMapping("/delete/member/{id}") public String delMember(@PathVariable Long id){members.deleteById(id); return "redirect:/team";}
}
