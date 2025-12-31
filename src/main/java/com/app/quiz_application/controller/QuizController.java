package com.app.quiz_application.controller;

import com.app.quiz_application.model.User;
import com.app.quiz_application.model.Question;
import com.app.quiz_application.service.QuizUserDetailsService;

import jakarta.validation.Valid;

import com.app.quiz_application.service.QuestionsService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.MultiValueMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Controller
public class QuizController {

    private final QuizUserDetailsService userService;
    private final QuestionsService questionsService;

    // Inyección de ambos servicios en el constructor
    public QuizController(QuizUserDetailsService userService, QuestionsService questionsService) {
        this.userService = userService;
        this.questionsService = questionsService;
    }

    // GET: Página de inicio de sesión
    @GetMapping("/login")
    public String login() {
        return "login";
    }

    // GET: Página de registro
    @GetMapping("/register")
    public String showRegisterPage(Model model) {
        model.addAttribute("user", new User()); // Objeto vacío para el form
        return "register";
    }

    // POST: Registrar un usuario
    @PostMapping("/register")
    public String registerUser(@Valid @ModelAttribute User user, BindingResult result) throws Exception {
        if (result.hasErrors()) {
            return "register";
        }

        userService.registerUser(user.getUsername(), user.getEmail(), user.getPassword(), user.getRole());
        return "redirect:/login";
    }

    // GET: Página de agregar cuestionarios (Solo Admin)
    @GetMapping("/admin/add-quiz")
    public String showAddQuizPage(Model model) {
        model.addAttribute("question", new Question());
        return "add-quiz";
    }

    // POST: Guarda preguntas
    @PostMapping("/admin/add-quiz")
    public String addQuiz(@Valid @ModelAttribute("question") Question question, BindingResult result,
            @RequestParam String rawOptions) {

        // LOG
        //System.out.println("Texto recibido en rawOptions: '" + rawOptions + "'");

        if (rawOptions == null || rawOptions.trim().isEmpty()) {
            result.rejectValue("options", "error.options", "Debes ingresar opciones");
        } else {
            // split descarta errores y limpiamos cada elemento individualmente
            List<String> optionsList = Arrays.stream(rawOptions.split(",")) // Split por coma simple
                    .map(String::trim) // Quita espacios de cada palabra
                    .filter(opt -> !opt.isEmpty()) // Quita elementos vacíos
                    .toList();

            System.out.println("Lista procesada (tamaño " + optionsList.size() + "): " + optionsList);

            question.setOptions(optionsList);

            if (optionsList.size() < 2) {
                result.rejectValue("options", "error.options", "Ingresa al menos 2 opciones separadas por comas");
            }
        }

        // Valida errores
        if (result.hasErrors()) {
            return "add-quiz";
        }

        // Guarda
        questionsService.addQuiz(question);
        System.out.println("¡Guardado exitoso!");
        return "redirect:/home";
    }

    // GET: Página de editar cuestionarios
    @GetMapping("/admin/edit-quiz/{id}")
    public String showEditQuizPage(@PathVariable Long id, Model model) {
        // Buscamos la pregunta existente en el servicio
        Question question = questionsService.getQuestionById(id);

        if (question == null) {
            return "redirect:/home"; // Si no existe, volvemos al home
        }

        model.addAttribute("question", question);
        return "edit-quiz";
    }

    // POST: Editar preguntas
    @PutMapping("/admin/edit-quiz")
    public String processEdit(@ModelAttribute Question question, @RequestParam String rawOptions) {
        List<String> list = Arrays.stream(rawOptions.split(","))
                .map(String::trim) // Elimina espacios en cada opción
                .filter(s -> !s.isEmpty())
                .collect(Collectors.toList());

        question.setOptions(list);

        // Quita espacios de la respuesta correcta
        if (question.getCorrectAnswer() != null) {
            question.setCorrectAnswer(question.getCorrectAnswer().trim());
        }

        questionsService.addQuiz(question);
        return "redirect:/home";
    }

    // GET/POST Eliminar preguntas
    @DeleteMapping("/admin/delete-quiz/{id}")
    public String deleteQuiz(@PathVariable Long id) {
        questionsService.deleteQuiz(id);
        return "redirect:/home";
    }

    /*
     * GET: Página de Home - Lista de preguntas
     **/
    @GetMapping("/home")
    public String home(Model model) {
        model.addAttribute("questions", questionsService.loadQuizzes());
        return "home";
    }
    /*
     * @GetMapping("/home")
     * public String home() {
     * return "home"; // Spring busca automáticamente: templates/home.html
     * }
     */

    // POST: Enviar respuestas
    @PostMapping("/submit-quiz")
    public String submitQuiz(@RequestParam MultiValueMap<String, String> formData, Model model) {
        // Obtiene las preguntas
        List<Question> allQuestions = questionsService.loadQuizzes();
        int score = 0;

        for (Question q : allQuestions) {
            // Obtenemos la respuesta del usuario
            String submittedAnswer = formData.getFirst("q" + q.getId());

            // Verificamos la respuesta no sea null
            if (submittedAnswer != null && q.getCorrectAnswer() != null) {

                // comprobar este tomando la respues correcta
                System.out.println("Pregunta ID: " + q.getId());
                System.out.println("Usuario marcó: [" + submittedAnswer + "]");
                System.out.println("   Respuesta Correcta: [" + q.getCorrectAnswer() + "]");

                // Comparamos la cadena simplificada
                if (simplify(submittedAnswer).equals(simplify(q.getCorrectAnswer()))) {
                    score++;
                    System.out.println("Pregunta " + q.getId() + ": ¡CORRECTO!");
                } else {
                    System.out.println("Pregunta " + q.getId() + ": INCORRECTO (Cuidado con los acentos)");
                }
            }

        }

        model.addAttribute("score", score);
        model.addAttribute("total", allQuestions.size());

        return "results";
    }

    // GET: Página de resultados
    @GetMapping("/results")
    public String showResults(Model model) {
        return "results";
    }

    // normaliza el texto de opciones
    private String simplify(String text) {
        if (text == null)
            return "";
        return java.text.Normalizer.normalize(text, java.text.Normalizer.Form.NFD).replaceAll("\\p{M}", "") // Quita los
                                                                                                            // acentos
                .toLowerCase() // Lo pasa a minúsculas
                .trim(); // Quita espacios
    }
}
