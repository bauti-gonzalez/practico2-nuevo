import java.util.LinkedList;
/**
 * Store details of club memberships.
 */
public class Club{
    public LinkedList<Membership> miembros;
    // Define any necessary fields here ...
    
    /**
     * @post Create a Club.
     */
    public Club()
    {
        miembros = new LinkedList<>();
     // "method not yet implemented"

    }

    /**
     * @post Add a new member to the club's list of members.
     */
    public void join(Membership member)
    {
        miembros.add(member);
        //"method not yet implemented"
        
    }

    /**
     * @post Returns the number of members (Membership objects) in
     *         the club.
     */
    public int numberOfMembers()
    {
        //"method not yet implemented" 
        return miembros.size();
    }
    /**
     * 
     * @pre 1 <= month =< 12
     * @post retorna el numero de miembros que hayan ingresado con ese mes
     * @param month
     * @return
     */
    public int joinedInMonth(int month){
        int cantMembers = 0;

        for(Membership miembro : miembros){
            if(miembro.getMonth() == month){
            cantMembers ++;
            }
        }

        return cantMembers;
    }


    /** 
     @pre {@code 1 <= ’month’ <= 12 && ’ye ar ’ >= 1900}
     @post Remove from the club ’scollectionall members who joined in the given month and year . And return a new collection
     with the members object who joined in the given month and year. 
    */
   public LinkedList<Membership> purge(int month, int year){
            LinkedList<Membership> purga = new LinkedList<>();

                for(Membership x: miembros){
                    if(x.getMonth() != month && x.getYear() != year){
                        purga.add(x);
                }
            }
        return purga;
    }
}

