package com.lpu.empController;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.lpu.empDao.EMPDao;
import com.lpu.entity.EMP;

@Controller
@Component
public class EMPController {
	
	@Autowired
	private EMPDao empdao;
	
	@RequestMapping("/register")
	public String register(Model  model) {
		model.addAttribute("emp",new EMP());
		return "register";
		
	}
	
	
	@RequestMapping("/save")
	public  String save(@ModelAttribute EMP emp) {
		empdao.saveEmp(emp);
		return "redirect:/displayAll";
	
	}
	
	//for printing all employees
	@RequestMapping("/displayAll")
	public String viewAllEmployees(Model model) {

        List<EMP> empList = empdao.findAllEmp();

        model.addAttribute("list", empList);  // sending to JSP

        return "displayAll";   // view.jsp
    }
	
	//for delete the emp
	@RequestMapping("/delete")
	public String deleteemp(@RequestParam("id") int id) {
		empdao.deleteEmp(id);
		return "redirect:displayAll";
		}
	
	
	@RequestMapping("/update")
	public String up(@RequestParam("id") int id, Model model) {
		 EMP emp = empdao.findById(id);
		    model.addAttribute("emp", emp);

		return "edit";
	}
	
	@RequestMapping("/merge")
	public String editEmp(@ModelAttribute EMP emp1) {
		   empdao.mergeEmp(emp1);

	    return "redirect:displayAll";   // update.jsp
	}
	
	

}
