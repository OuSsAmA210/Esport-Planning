import java.util.ArrayList;

public class prestation {
    private int id;
    private String nom_projet;
    private String nom_client;

    public prestation(){}

    public prestation(int id ,String nom_projet, String nom_client){
        this.id=id;
        this.nom_projet=nom_projet;
        this.nom_client=nom_client;

        public int getid() {
            return id;
        }

        public void setid(int id) {
            this.id = id;
        }

        public String getnom_projet() {
            return nom_projet;
        }

        public void setnom_projet(String nom_projet) {
            this.nom_projet = nom_projet;
        }
        public int getnom_client() {
            return nom_client;
        }

        public void setnot_client(int nom_client) {
            this.nom_client = client;
        }
        List[prestation] prestation =new ArrayList<>();


        @Override
        public String toString() {
            return "Prestation{" +
                    "id=" + id +
                    ", nom_projet=" + nom_projet +
                    ", nom_client='" + nom_client + '\''

                    '}';
        }
        @Override
        public boolean equals(Object obj) {

            if(obj instanceof prestation p) {
                return p.getid() == this.getid() && p.getnom_projet() == this.getnom_projet();
            }
            return false;
        }
        @Override
        public int hashCode() {
            int result = 17;
            result = result + id * 31 + nom_client.hashCode() * 101 + nom_projet.hashCode() * 11;
            return result;
        }

         void ajouterPrestation(prestation p) throws InvalidException, Exception{
                if(searchprestation(p) == -1){
                        prestation.add(p);
                    }else{
                        throw new InvalidException();
                    }
                }
            }else{
                throw new Exception();
            }
        }
        public void afficherNbrPrestation(){

        }

        public List<prestation> prestationparclient[String]


}
