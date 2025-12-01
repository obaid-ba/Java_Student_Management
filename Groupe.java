package Atelier08;

public class Groupe {
	private String code;
	private String intitule;
    public Groupe(String code, String intitule) {
        this.code = code;
        this.intitule = intitule;
    }
    
    public String getCode() {
        return code;
    }
    
    public String getIntitule() {
        return intitule;
    }
    
    public void setCode(String code) {
        this.code = code;
    }
    
    public void setIntitule(String intitule) {
        this.intitule = intitule;
    }
    @Override
    public String toString() {
        return code + " " + intitule;
    }
}
