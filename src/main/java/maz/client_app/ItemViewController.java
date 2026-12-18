package maz.client_app;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import maz.client_app.dto.CreateItemRequestDTO;
import maz.client_app.dto.UpdateItemRequestDTO;
import maz.client_app.service.ItemService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequiredArgsConstructor
@RequestMapping("/items")
public class ItemViewController {
    private final ItemService itemService;
    /*NOTE:
     * this controller handles browser reqs, not API reqs
     * @Controller-used for MVC server rendered views & returns a HTML page
     * @RestController-used for returning raw data - JSON & is consumed by a frontend client app/mobile
     * */

    @GetMapping
    public String displayItems(Model model) {
        model.addAttribute("items", itemService.getAllItems());
        return "item-list";

    }

    //    create form
    @GetMapping("/new")
    public String showCreateForm() {
        return "item-form";
    }

    /* using @RequestParam 4 form submission 2 keep Thymeleaf binding straightforward
      this client still sends DTOs to item MS
      */
    @PostMapping
    public String createItem(
            @Valid
            @ModelAttribute CreateItemRequestDTO req,
            BindingResult bindingResult,
            RedirectAttributes rd
    ) {
        if (bindingResult.hasErrors()) {
/* BindingResult captures validation errors so u can return to the form &
            display them without throwing an exception */
            return "item-form";
        }

        itemService.createItem(req);
        rd.addFlashAttribute("successMsg", "Item created successfully");
        return "redirect:/items";
    }

    //    edit form
    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("item", itemService.getItemById(id));
        return "edit-item";

    }

    //update why is it post
    //HTML forms support GET & POST n this is a thymeleaf form- even del is Post
    //then client APP makes the actual PUT req to Item MS thru RestTemplate
    @PostMapping("/{id}/edit")
    public String updateItem(
            @Valid
            @PathVariable Long id,
            @ModelAttribute UpdateItemRequestDTO updateReq,
            BindingResult bd,
            RedirectAttributes rd) {
        if (bd.hasErrors()) {
            return "item-form";
        }
        itemService.updateItem(id, updateReq);
        rd.addFlashAttribute("successMsg", "Item updated successfully");
        return "redirect:/items";
    }

    @PostMapping("{id}/delete")
    public String deleteItem(@PathVariable Long id,
                             RedirectAttributes rd) {
        itemService.deleteItem(id);
        rd.addFlashAttribute("successMsg", "Item deleted successfully");
        return "redirect:/items";

    }

}

