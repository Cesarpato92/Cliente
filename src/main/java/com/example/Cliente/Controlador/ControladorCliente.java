package com.example.Cliente.Controlador;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;

import com.example.Cliente.Modelo.Cliente;


@Controller
@RequestMapping("/clientes")
public class ControladorCliente {

    //Inyectar el servicio
    @Autowired
    private com.example.Cliente.Servicio.ServicioCliente servicioCliente;

    //Endpoint para listar todos los clientes
    @GetMapping
    public String listarClientes(Model model)
    {
        model.addAttribute("clientes", servicioCliente.listarClientes());
        return "clientes";
    }

    @GetMapping("/nueva")
    public String mostrarFormularioDeRegistro(Model model)
    {
        Cliente cliente = new Cliente();
        model.addAttribute("cliente", cliente);
        model.addAttribute("esEdicion", false);
        return "form-cliente";
    }

    @GetMapping("/editar/{cedula}")
    public String editarCliente(@PathVariable Long cedula, Model model)
    {
        Cliente cliente = servicioCliente.obtenerClientePorCedula(cedula);
        if (cliente == null) {
            return "redirect:/clientes";
        }
        model.addAttribute("cliente", cliente);
        model.addAttribute("esEdicion", true);
        return "form-cliente";
    }

    @PostMapping("/guardar")
    public String guardarCliente(@Validated @ModelAttribute Cliente cliente, BindingResult result, Model model)
    {
        if(result.hasErrors()){
            model.addAttribute("esEdicion", cliente.getCedula() != null);
            return "form-cliente";
        }

        // Solo valida cédula duplicada si es un nuevo cliente
        Cliente clienteExistente = servicioCliente.obtenerClientePorCedula(cliente.getCedula());
    
        if (clienteExistente != null && !clienteExistente.getCedula().equals(cliente.getCedula())) {
            model.addAttribute("error", "La cédula ya está registrada.");
            model.addAttribute("esEdicion", false);
            return "form-cliente";
        }

        servicioCliente.guardarCliente(cliente);
        return "redirect:/clientes?success";
    }

    @GetMapping("/eliminar/{cedula}")
    public String eliminarCliente(@PathVariable Long cedula)
    {
        servicioCliente.eliminarCliente(cedula);
        return "redirect:/clientes?deleted";
    }
}
