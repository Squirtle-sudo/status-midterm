/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package status;

/**
 * MidTerm-Exam
 * @author srinivsi
 */

public class StausUser 
{
    private enum cases{
        ZERO,ONE,TWO,THREE,FOUR;
    }
    private enum uses{
        REJECTED, PENDING, PROCESSING, APPROVED, COMPLETED, NOT_VALID_CODE;
    }
   public void statusDetail(String code)
{
    cases one = cases.ZERO;
    cases two = cases.ONE;
    cases three = cases.TWO;
    cases four = cases.THREE;
    cases five = cases.FOUR;

        if (code.toUpperCase() == one.toString()){
            System.out.println(uses.REJECTED);
        }
        else if (code.toUpperCase() == two.toString())
            System.out.println(uses.PENDING);
        else if (code.toUpperCase() == three.toString())
            System.out.println(uses.PROCESSING);
        else if (code.toUpperCase() == four.toString())
            System.out.println(uses.APPROVED);
        else if (code.toUpperCase() == five.toString())
            System.out.println(uses.COMPLETED);
        else
            System.out.println(uses.NOT_VALID_CODE.toString());
}
 
}
