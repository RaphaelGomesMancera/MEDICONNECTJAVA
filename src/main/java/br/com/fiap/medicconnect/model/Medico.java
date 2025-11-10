package br.com.fiap.medicconnect.model;

public class Medico {
    private Long id;
    private String nome;
    private String crm;
    private Long especialidadeId;

    public Medico(){}
    public Medico(Long id, String nome, String crm, Long especialidadeId){
        this.id=id; this.nome=nome; this.crm=crm; this.especialidadeId=especialidadeId;
    }

    public Long getId(){ return id; }
    public void setId(Long id){ this.id=id; }
    public String getNome(){ return nome; }
    public void setNome(String nome){ this.nome=nome; }
    public String getCrm(){ return crm; }
    public void setCrm(String crm){ this.crm=crm; }
    public Long getEspecialidadeId(){ return especialidadeId; }
    public void setEspecialidadeId(Long especialidadeId){ this.especialidadeId=especialidadeId; }
}
