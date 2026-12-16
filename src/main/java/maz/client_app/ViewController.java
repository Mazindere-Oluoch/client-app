package maz.client_app;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class ViewController {
    private final ItemService itemService;
/*NOTE:
* @Controller-used for MVC server rendered views & returns a HTML page
* @RestController-used for returning raw data - JSON & is consumed by a frontend client app/mobile
* */

    @GetMapping("/items")
    public String displayItems(Model model){
        model.addAttribute("items", itemService.getAllItems());
        return "item-list";

    }
}
