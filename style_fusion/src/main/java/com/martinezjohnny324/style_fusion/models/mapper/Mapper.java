package com.martinezjohnny324.style_fusion.models.mapper;

import com.martinezjohnny324.style_fusion.models.Categoria;
import com.martinezjohnny324.style_fusion.models.Cliente;
import com.martinezjohnny324.style_fusion.models.Infraestructura;
import com.martinezjohnny324.style_fusion.models.Membresia;
import com.martinezjohnny324.style_fusion.models.Users;
import com.martinezjohnny324.style_fusion.models.dto.CategoriaDto;
import com.martinezjohnny324.style_fusion.models.dto.ClienteDto;
import com.martinezjohnny324.style_fusion.models.dto.InfraestructuraDto;
import com.martinezjohnny324.style_fusion.models.dto.MembresiaDto;
import com.martinezjohnny324.style_fusion.models.dto.UsersDto;
import java.util.stream.Collectors;


public class Mapper {

    public Mapper(){

    }
    

        public MembresiaDto EntityToDto(Membresia memb){
        MembresiaDto mDto = new MembresiaDto();
        mDto.setId(memb.getId());
        mDto.setNombrePlan(memb.getNombrePlan());
        mDto.setDescripcion(memb.getDescripcion());
        mDto.setPrecio(memb.getPrecio());
        mDto.setcDto(memb.getClientes() != null 
                        ? memb.getClientes().stream().map(this::EntityToDto).collect(Collectors.toList())
                        : null
                        );
        
        return  mDto;
    }

    public Membresia DtoToEntity (MembresiaDto mDto){
        Membresia m = new Membresia();
        m.setId(mDto.getId());
        m.setNombrePlan(mDto.getNombrePlan());
        m.setDescripcion(mDto.getDescripcion());
        m.setPrecio(mDto.getPrecio());
        m.setClientes(mDto.getcDto() != null
                        ? mDto.getcDto().stream().map(this::DtoToEntity).collect(Collectors.toList())
                    : null
                    );
                    
        return m;
    }



    public ClienteDto EntityToDto(Cliente cliente){
        ClienteDto cDto = new ClienteDto();
        cDto.setId(cliente.getId());
        cDto.setNombre(cliente.getNombre());
        cDto.setApellido(cliente.getApellido());
        cDto.setEmail(cliente.getEmail());
        cDto.setFechaRegistro(cliente.getFechaRegistro());
        if(cliente.getMembresia()!=null){
            cDto.setId_Membresia(cliente.getMembresia().getId());
            cDto.setNombrePlan(cliente.getMembresia().getNombrePlan());
        }
        if(cliente.getUser()!=null){
            cDto.setId_user(cliente.getUser().getId());
        }
        return  cDto;

    }

    public Cliente DtoToEntity(ClienteDto cDto){
        Cliente c = new Cliente(); 
        c.setId(cDto.getId());
        c.setNombre(cDto.getNombre());
        c.setApellido(cDto.getApellido());
        c.setEmail(cDto.getEmail());
        c.setFechaRegistro(cDto.getFechaRegistro());
        if(cDto.getId_Membresia() != null){
            Membresia m = new Membresia();
            m.setId(cDto.getId_Membresia());
        c.setMembresia(m);
        }
        
        if(cDto.getId_user() != null){
            Users u = new Users();
            u.setId(cDto.getId_user());
        c.setUser(u);    
        } 

        return c;
    }



    public UsersDto EntityToDto(Users u){
        UsersDto uDto = new UsersDto();
        uDto.setId(u.getId());
        uDto.setName(u.getName());
        uDto.setUsername(u.getUsername());
        uDto.setEmail(u.getEmail());
        uDto.setPassword(u.getPassword());
        uDto.setRole(u.getRole());
        uDto.setCreatedAt(u.getCreatedAt());
        uDto.setcDto(u.getCliente() != null ? EntityToDto(u.getCliente()) : null);

        return uDto;
    }

    public Users DtoToEntity(UsersDto uDto){
        Users u = new Users();
        u.setId(uDto.getId());
        u.setName(uDto.getName());
        u.setUsername(uDto.getUsername());
        u.setEmail(uDto.getEmail());
        u.setPassword(uDto.getPassword());
        u.setRole(uDto.getRole());
        u.setCreatedAt(uDto.getCreatedAt()); 
        u.setCliente(uDto.getcDto() != null ? DtoToEntity(uDto.getcDto()) :null);

        return  u;

    }


    public InfraestructuraDto EntityToDto(Infraestructura inf){

        InfraestructuraDto iDto = new InfraestructuraDto();
         iDto.setId(inf.getId());
         iDto.setNombreServicios(inf.getNombreServicios());
         iDto.setProveedor(inf.getProveedor());
         iDto.setPlan(inf.getPlan());
         iDto.setCostoMensual(inf.getCostoMensual());
         iDto.setMoneda(inf.getMoneda());
         iDto.setActivo(inf.isActivo());
         iDto.setNotas(inf.getNotas());
        if (inf.getCategoria()!=null) {
                iDto.setId_categoria(inf.getCategoria().getId());
                iDto.setNombreCategoria(inf.getCategoria().getNombre());           
        }

         return iDto;

    }

    public Infraestructura DtoToEntity(InfraestructuraDto infDto){
        Infraestructura inf = new Infraestructura();
        inf.setId(infDto.getId());
        inf.setNombreServicios(infDto.getNombreServicios());
        inf.setProveedor(infDto.getProveedor());
        inf.setPlan(infDto.getPlan());
        inf.setCostoMensual(infDto.getCostoMensual());
        inf.setMoneda(infDto.getMoneda());
        inf.setActivo(infDto.isActivo());
        inf.setNotas(infDto.getNotas());
        if (infDto.getId_categoria()!=null) {
            Categoria c = new Categoria();
            c.setId(infDto.getId_categoria());
            c.setNombre(infDto.getNombreCategoria());
            inf.setCategoria(c);
        }
        return inf;
        
    }

    public CategoriaDto EntityToDto(Categoria cat){
        CategoriaDto caDto = new CategoriaDto();
        caDto.setId(cat.getId());
        caDto.setNombre(cat.getNombre());
        caDto.setDescripcion(cat.getDescripcion());
        caDto.setIfDto(cat.getServicios()!=null ?
                                cat.getServicios().stream().map(this::EntityToDto).collect(Collectors.toList())
                                :null);
        return caDto;
    }
        

    

    public Categoria DtoToEntity(CategoriaDto caDto){
        Categoria c = new Categoria();
        c.setId(caDto.getId());
        c.setNombre(caDto.getNombre());
        c.setDescripcion(caDto.getDescripcion());
        c.setServicios(caDto.getIfDto()!=null ?
                        caDto.getIfDto().stream().map(this::DtoToEntity).collect(Collectors.toList())
                    :null); 
        return c;                
    }

}
