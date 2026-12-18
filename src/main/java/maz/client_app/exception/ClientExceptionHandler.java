package maz.client_app.exception;

import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.ModelAndView;

import java.util.stream.Collectors;

@ControllerAdvice
public class ClientExceptionHandler {
    //exception handler should return a ModelAndView. You don't need ResponseEntity<ErrorResponse>
    // here because you're rendering an HTML page, not returning a JSON response.

    @ExceptionHandler(ServiceCommunicationException.class)
    public ModelAndView handleServiceCommunication(ServiceCommunicationException ex) {
        ModelAndView mav = new ModelAndView("error");
        mav.addObject("message",
                "Item service is currently unavailable. Please try again later.");
        return mav;
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ModelAndView handleNotFound(ResourceNotFoundException ex) {
        ModelAndView mav = new ModelAndView("error");
        mav.addObject("message", ex.getMessage());

        return mav;
    }

    @ExceptionHandler(ConflictException.class)
    public ModelAndView handleConflict(ConflictException ex) {
        ModelAndView mav = new ModelAndView("error");
        mav.addObject("message", ex.getMessage());
        return mav;
    }

//    MethodArgumentNotValidException is normally thrown when Spring validates an object such as a @RequestBody or @ModelAttribute.
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ModelAndView handleValidationExceptions(MethodArgumentNotValidException ex) {

        String message = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> error.getDefaultMessage())
                .collect(Collectors.joining(", "));

        ModelAndView mav = new ModelAndView("error");
        mav.addObject("message", message);

        return mav;
    }
}
