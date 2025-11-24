package br.com.fiap.model;

public class Rotina {
    private Long id;
    private String dia;
    private String horario;
    private String atividade;
    private Long usuarioId;

    public Long getId(){return id;}
    public void setId(Long id){this.id=id;}
    public String getDia(){return dia;}
    public void setDia(String dia){this.dia=dia;}
    public String getHorario(){return horario;}
    public void setHorario(String horario){this.horario=horario;}
    public String getAtividade(){return atividade;}
    public void setAtividade(String atividade){this.atividade=atividade;}
    public Long getUsuarioId(){return usuarioId;}
    public void setUsuarioId(Long usuarioId){this.usuarioId=usuarioId;}
}
