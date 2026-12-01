public class Perro {

        private String nombre;
        private String raza;
        private int edadAnios;
        private double pesoKg;

        public Perro(String nombre, String raza, int edadAnios, double pesoKg) {

            this.nombre = nombre;
            this.raza = raza;
            this.edadAnios = edadAnios;
            this.pesoKg = pesoKg;

        }

        public String getNombre() {
            return nombre;
        }

        public String getRaza() {
            return raza;
        }

        public int getEdadAnios() {
            return edadAnios;
        }

        public double getPesoKg() {
            return pesoKg;
        }

        public void setNombre(String nombre) {
            this.nombre = nombre;
        }

        public void setRaza(String raza) {
            this.raza = raza;
        }

        public void setEdadAnios(int edadAnios) {
            this.edadAnios = edadAnios;
        }

        public void setPesoKg(double pesoKg) {
            this.pesoKg = pesoKg;
        }

        public String requiereRevisionAnual() {

            if (edadAnios > 7) {
                return "Necesita revisión anual";
            } else {
                return "No necesita revisión anual";
            }

        }

    }

