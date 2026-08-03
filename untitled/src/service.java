public class service extends prestation{
    protected int nombre_heure;
    protected int prix_heure;

    public service(){}

    public service(int id ,String nom_projet, String nom_client, int nombre_heure, int prix_heure){
        super(id , nom_projet , nom_client);
        this.nombre_heure=nombre_heure;
        this.prix_heure=prix_heure;


    }}
