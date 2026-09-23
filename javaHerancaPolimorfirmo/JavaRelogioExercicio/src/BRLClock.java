public non-sealed class BRLClock extends Clock {

    // 1 - Atributos
    // 2 - Construtores
    // 3 - Getters e Setters
    
    // 4 - Métodos
    //@Override
    //public void retornarHoraCompleta() {
    //    System.out.printf("A hora completa atualmente no Brasil é ");
    //   System.out.println("Hora: " + getHour() + " Minutos: " + getMinute() + " Segundos: " + getSecond());
    //}
    @Override
    public String retornarHoraCompleta() {
        //String resultado = getHour() + ":" + getMinute() + ":" + getSecond();
        String resultado = String.format("%2d:%2d:%2d", getHour(),getMinute(),getSecond());
        return resultado;

    }

}
