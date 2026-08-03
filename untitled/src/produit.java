public class produit extends prestation{
    protected int prix_total;
    protected String date_livraison;

    public produit(){}

    public produit(int id , String nom_projet , String nom_client, int prix_total , String date_livraison){
        super(id , nom_projet , nom_client);
        this.prix_total=prix_total;
        this.date_livraison=date_livraison;

    }
}

