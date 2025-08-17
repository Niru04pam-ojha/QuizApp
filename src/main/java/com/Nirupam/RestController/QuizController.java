package com.Nirupam.RestController;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Nirupam.Dao.UserDataDao;
import com.Nirupam.JWTSecurityUtils.JwtUtil;
import com.Nirupam.binding.LoginDataSubmission;
import com.Nirupam.binding.QuizResult;
import com.Nirupam.binding.QuizSubmission;
import com.Nirupam.binding.UserDataSubmission;
import com.Nirupam.binding.WrongQuestions;
import com.Nirupam.model.AuthenticationRequest;
import com.Nirupam.model.AuthenticationResponse;
import com.Nirupam.service.MyUserDetailsService;
import com.Nirupam.service.QuizService;
import com.Nirupam.util.Question;
import com.Nirupam.util.Quiz;
import com.Nirupam.util.UserData;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;


import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;


@Controller
public class QuizController {
	
	@Autowired
    private AuthenticationManager authenticationManager;
	
	 @Autowired
	  private MyUserDetailsService userDetailsService;
	
	@Autowired
	private QuizService quizservice;
	
	@Autowired
	private UserDataDao userdatadao;
	
	@Autowired
	private JwtUtil jwtutil;
	
	@GetMapping("/")
	public String getHomePage() {
		return "home"; 
	}
	
	@GetMapping("/signup")
	public String loadSignupPage(Model model) {
		model.addAttribute("userDataSubmission",new UserDataSubmission());
		return "signup";
	}
	
	@PostMapping("/signup")
	public String handleUserData(@Valid @ModelAttribute UserDataSubmission userDataSubmission,BindingResult result) {
		 if (result.hasErrors()) {
		        return "signup"; // Redisplay form with errors
		    }
		UserData user=new UserData();
		user.setEmail(userDataSubmission.getEmail());
		user.setUsername(userDataSubmission.getUsername());
		user.setPassword(userDataSubmission.getPassword());
		user.setRole("ROLE_USER");
		
		userdatadao.save(user);
		
		
		return "aftersignup";
		
	}
	
	@GetMapping("/login")
	public String loadLoginPage(Model model) {
		model.addAttribute("loginDataSubmission", new LoginDataSubmission());
		return "Login";
	}
	
	
	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody AuthenticationRequest request,HttpServletResponse response,Model model) {
	    try {
	        authenticationManager.authenticate(
	            new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
	        );


	    final UserDetails userDetails = userDetailsService.loadUserByUsername(request.getUsername());
	    final String jwt = jwtutil.generateToken(userDetails);

	    System.out.println(jwt);
	    return ResponseEntity.ok(new AuthenticationResponse(jwt));
       
	    //return ResponseEntity.ok("Login successful");
	    }catch(AuthenticationException ex) {
	        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid username or password");
	    }
	}
	@GetMapping("/createquizes")
	public String getCreateQuizPage() {
	    return "createquiz"; 
	}

	
	@PostMapping("/create")
	public String createQuiz(@RequestParam String category,@RequestParam String title,Model model){
		
		quizservice.createQuiz(category,title);
		model.addAttribute("title", title); 
		return "questioncreated";
		//return new ResponseEntity<>("created",HttpStatus.OK);
	}
	
	@GetMapping("/seequestions")
	public String seeQuestions(@RequestParam String title,Model model){
	     List<Question> questions = quizservice.seeQuestions(title);
	    model.addAttribute("questions",questions);
	    model.addAttribute("quizSubmission", new QuizSubmission());
		return "filteredquestions";
	}
	
	@PostMapping("/submitquiz")
	public String submitQuiz(@ModelAttribute QuizSubmission quizSubmission,Model model,HttpSession session) {
		QuizResult result=quizservice.calculateScore(quizSubmission);
		model.addAttribute("quizResult", result);
		session.setAttribute("wrongQuestions", result.getWrongQuestions());
		return "result";
	}
	
	@GetMapping("/viewwrong")
	public String viewWrongQuestions(Model model, HttpSession session) {
	    List<WrongQuestions> wrongQuestions = (List<WrongQuestions>) session.getAttribute("wrongQuestions");
	    model.addAttribute("wrongQuestions", wrongQuestions);
	    return "viewwrongQuestions";
	}

}
