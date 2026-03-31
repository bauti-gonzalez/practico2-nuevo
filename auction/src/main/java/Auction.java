import java.util.ArrayList;

/**
 * Clase que modela una subasta
 */
public class Auction
{
    private ArrayList<Lot> lots;
    private int nextLotNumber;
    // Define any necessary fields here ...

    /**
     * @post Una subasta es creada.
     */
    public Auction()
    {
        lots = new ArrayList<>();
        nextLotNumber = 1;
    }

    /**
     * @post Un nuevo lote es agregado a la subasta.
     */
    public void enterLot(String description)
    {
        lots.add(new Lot(nextLotNumber, description));
        nextLotNumber++;
    }

    /**
     * @post Retorna el número más grande de lote.
     */
    public int maxLotNumber() {
        return nextLotNumber - 1;
    }


    /**
     * @post Retorna una representación String de todos los lotes.
     */
    public String toString()
    {
        String result = "";
        for (Lot lot : lots) {
          result += lot.toString() + "\n";
        }
        return result;
    }
    
    /**
     * @pre {@code 0 < lotNumber <= maxLotNumber()}
     * @post Una oferta por el lote es realizada. 
     */
    public boolean makeABid(int lotNumber, Person bidder, long value)
    {
        Lot selectedLot = getLot(lotNumber);
        if(selectedLot != null) {
          Bid bid = new Bid(bidder, value);
          return selectedLot.bidFor(bid);
        }
        return false;
    }

    /**
     * @pre {@code 0 < lotNumber <= maxLotNumber()}.
     * @post El lote con el número deseado es devuelto.
     */
    public Lot getLot(int lotNumber)
    {
        for(Lot l: lots) {
          if(l.getNumber() == lotNumber) {
            return l;
          }
        }
        return null;
    }
    
    /**
     * @post La subasta está cerrada y los lotes vendidos son mostrados por pantalla.
     */
    public void close() {
        //TODO: implementar este método
    }
    
    /**
     * @pre {@code 0 < lotNumber <= maxLotNumber()}.
     * @post La oferta ganadora para el lote 'lotNumber' es retornada.
     */
    public Bid getHighestBid(int lotNumber) {
        return null; //TODO: implementar este método
    }
    
    /**
     * @post Una lista con todos los lotes sin vender es devuelta.
     */
    public ArrayList<Lot> getUnsold() {
        return null; //TODO: implementar este método
    }
    
}
