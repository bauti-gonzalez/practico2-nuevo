

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ClockDisplayTest
{
    @Test
    public void test1()
    {
        
        ClockDisplay clock = new ClockDisplay();
        clock.setTime(22,30);
        assertEquals(clock.getTime(),"22:30");
    }

    
    
}


