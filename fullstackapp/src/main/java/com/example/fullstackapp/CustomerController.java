package com.example.fullstackapp;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
public class CustomerController {

    @Autowired
    private CustomerRepository repo;

    @GetMapping("/")
    public String listCustomers(Model model) {
        model.addAttribute("customers", repo.findAll());
        model.addAttribute("customer", new Customer());
        return "index";
    }
    @PostMapping("/create")
    public String addCustomer(@ModelAttribute Customer customer) {
        System.out.println("Saving customer: " + customer);
        repo.save(customer);
        return "redirect:/";
    }

    @GetMapping("/search")
    public String search(@RequestParam("query") String query, Model model) {
        List<Customer> customers = repo.findByName(query);
        model.addAttribute("customers", customers);
        model.addAttribute("customer", new Customer());
        return "index"; // Return to the same page with search results
    }

    @PostMapping("/delete")
    @Transactional
    public String delete(@RequestParam("name") String name) {
        List<Customer> customersToDelete = repo.deleteByName(name);
        System.out.println("Deleted customers: " + customersToDelete);
        return "redirect:/";
    }
 }