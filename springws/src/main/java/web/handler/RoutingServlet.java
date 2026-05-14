package web.handler;

import javax.servlet.http.HttpServletRequest;

import web.service.DateUtilityService;
import web.service.ScienceUtilityService;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.web.servlet.view.RedirectView;

import web.service.LoginService;
import web.service.MathQuestionService;

@Controller
@RequestMapping("/")
public class RoutingServlet {

	@GetMapping("/")
	public String welcome() {
		System.out.println("Welcome ...");
		return "view-welcome";
	}
	

	@GetMapping("/login")
	public String loginView() {
		System.out.println("login view...");
		return "view-login";
	}
	

	@PostMapping("/login")
	public RedirectView login(
			HttpServletRequest request, 
			RedirectAttributes redirectAttributes) {
		System.out.println("login form...");
		String username = request.getParameter("username");
		String password = request.getParameter("passwd");
		String dob = request.getParameter("dob");
		
		System.out.println("Username/password: " + username + ", " + password);
		
		RedirectView redirectView = null;
		if (LoginService.login(username, password, dob)) {
			redirectView = new RedirectView("/q1", true);
		} else {
			// Login failed, stay with login page.
			//
			redirectView = new RedirectView("/login", true);
			// Show error message
			//
			redirectAttributes.addFlashAttribute("message", "Incorrect credentials.");
		}
		
		return redirectView;
	}
	

	@GetMapping("/q1")
	public String q1View() {		
		System.out.println("q1 view...");
		return "view-q1";
	}

	@PostMapping("/q1")
	public RedirectView q1(
			HttpServletRequest request, 
			RedirectAttributes redirectAttributes) {
		System.out.println("q1 form...");
		String number1 = request.getParameter("number1");
		String number2 = request.getParameter("number2");
		String resultUser = request.getParameter("result");
		
		double calculatedResult = MathQuestionService.q1Addition(number1, number2);
		System.out.println(
				"User result: " + resultUser + ", answer: " + calculatedResult);
		
		RedirectView redirectView = null;
		if (calculatedResult == Double.valueOf(resultUser)) {
			redirectView = new RedirectView("/q2", true);
		} else {
			// Q1 wrong.
			//
			redirectView = new RedirectView("/q1", true);
			// Show error message
			//
			redirectAttributes.addFlashAttribute("message", "Wrong answer, try again.");
		}		
		return redirectView;
	}	
	

	@GetMapping("/q2")
	public String q2View() {		
		System.out.println("q2 view...");
		return "view-q2";
	}	


	@PostMapping("/q2")
	public RedirectView q2(HttpServletRequest request, RedirectAttributes redirectAttributes) {
		System.out.println("q1 form...");
		String number1 = request.getParameter("number1");
		String number2 = request.getParameter("number2");
		String resultUser = request.getParameter("result");
		
		double calculatedResult = MathQuestionService.q2Subtraction(number1, number2);
		System.out.println("User result: " + resultUser + ", answer: " + calculatedResult);
		
		RedirectView redirectView = null;
		if (calculatedResult == Double.valueOf(resultUser)) {
			redirectView = new RedirectView("/q3", true);
		} else {
			// Q1 wrong
			//
			redirectView = new RedirectView("/q2", true);
			// Show error message
			//
			redirectAttributes.addFlashAttribute("message", "Wrong answer, try again.");
		}		
		return redirectView;
	}	
	

	@GetMapping("/q3")
	public String q3View() {		
	    System.out.println("q3 view...");
	    return "view-q3";
	}		

	@PostMapping("/q3")
	public RedirectView q3(HttpServletRequest request, RedirectAttributes redirectAttributes) {
	    System.out.println("q3 form...");
	    String number1 = request.getParameter("number1");
	    String number2 = request.getParameter("number2");
	    String resultUser = request.getParameter("result");
	    
	    double calculatedResult = MathQuestionService.q3Multiplication(number1, number2);
	    System.out.println("User result: " + resultUser + ", answer: " + calculatedResult);
	    
	    RedirectView redirectView = null;
	    if (calculatedResult == Double.valueOf(resultUser)) {
	        redirectView = new RedirectView("/q4", true);
	    } else {
	        redirectView = new RedirectView("/q3", true);
	        redirectAttributes.addFlashAttribute("message", "Wrong answer, try again.");
	    }
	    return redirectView;
	}
	
	@GetMapping("/q4")
	public String q4View() {
	    System.out.println("q4 view...");
	    return "view-q4";  // Shows form asking for date input and "X days before"
	}

	@PostMapping("/q4")
	public RedirectView q4(HttpServletRequest request, RedirectAttributes redirectAttributes) {
	    String dateStr = request.getParameter("date");
	    String daysStr = request.getParameter("days");
	    String userAnswer = request.getParameter("result");

	    RedirectView redirectView;

	    try {
	        int days = Integer.parseInt(daysStr);
	        if (days < 0) {
	            throw new IllegalArgumentException("Negative days not allowed");
	        }

	        String expected = DateUtilityService.getDateBefore(dateStr, days);

	        if (userAnswer.equals(expected)) {
	            redirectView = new RedirectView("/q5", true);
	        } else {
	            redirectAttributes.addFlashAttribute("message", "Wrong answer, try again.");
	            redirectView = new RedirectView("/q4", true);
	        }

	    } catch (Exception e) {
	        redirectAttributes.addFlashAttribute("message", "Invalid input, try again.");
	        redirectView = new RedirectView("/q4", true);
	    }

	    return redirectView;
	}


	@GetMapping("/q5")
	public String q5View() {
	    System.out.println("q5 view...");
	    return "view-q5";  // Shows form asking for date and days after
	}

	@PostMapping("/q5")
	public RedirectView q5(HttpServletRequest request, RedirectAttributes redirectAttributes) {
	    System.out.println("q5 form...");
	    String dateStr = request.getParameter("date");
	    String daysStr = request.getParameter("days");
	    String userAnswer = request.getParameter("result");

	    RedirectView redirectView;

	    try {
	        int days = Integer.parseInt(daysStr);
	        String expected = DateUtilityService.getDateAfter(dateStr, days);

	        System.out.println("User result: " + userAnswer + ", expected: " + expected);

	        if (userAnswer.equals(expected)) {
	            redirectView = new RedirectView("/q6", true);
	        } else {
	            redirectAttributes.addFlashAttribute("message", "Wrong answer, try again.");
	            redirectView = new RedirectView("/q5", true);
	        }

	    } catch (Exception e) {
	        redirectAttributes.addFlashAttribute("message", "Invalid input, try again.");
	        redirectView = new RedirectView("/q5", true);
	    }

	    return redirectView;
	}
	
	@GetMapping("/q6")
	public String q6View() {
	    System.out.println("q6 view...");
	    return "view-q6"; // This should match the name of your Q6 HTML/JSP file
	}

	  


	@PostMapping("/q6")
	public RedirectView q6(HttpServletRequest request, RedirectAttributes redirectAttributes) {
	    System.out.println("q6 form...");
	    String massStr = request.getParameter("mass");
	    String accelerationStr = request.getParameter("acceleration");
	    String userResultStr = request.getParameter("result");

	    RedirectView redirectView;

	    try {
	        double mass = Double.parseDouble(massStr);
	        double acceleration = Double.parseDouble(accelerationStr);
	        double userResult = Double.parseDouble(userResultStr);

	        double expected = ScienceUtilityService.calculateForce(mass, acceleration);
	        expected = Math.round(expected * 1_000.0) / 1_000.0;
	        userResult = Math.round(userResult * 1_000.0) / 1_000.0;

	        System.out.println("User result: " + userResult + ", expected: " + expected);

	        if (Double.compare(expected, userResult) == 0) {
	            redirectView = new RedirectView("/end", true);
	        } else {
	            redirectView = new RedirectView("/q6", true);
	            redirectAttributes.addFlashAttribute("message", "Wrong answer, try again.");
	        }
	    } catch (Exception e) {
	        redirectView = new RedirectView("/q6", true);
	        redirectAttributes.addFlashAttribute("message", "Invalid input, try again.");
	    }

	    return redirectView;
	}


	@GetMapping("/end")
	public String endView() {        
	    System.out.println("Welcome back to the main screen.");
	    return "view-welcome";
	}
	


}