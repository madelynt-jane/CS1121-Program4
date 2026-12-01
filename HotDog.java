/**
 * Represents a hot dog menu with 128 combinations.
 * This class prints out the menu.
 * @author Maddie Thompson <madelynt@mtu.edu>
 * Class: CS1121
 * @version 1.0
 */
public class HotDog 
{
   /**
    * Prints out the menu while looping through every possible combination.
    * @return the number of combinations.
    */
   public long printMenu() 
   {
        String[] toppings = {
            "ketchup", "mustard", "chopped onions", "tomato wedge", "sweet relish",
            "sport peppers", "sauerkraut"
        };

        int[] price = {
            15, 17, 20, 25, 30, 35, 45
        };

        long count = 0;
        int baseCost = 99;

        for (int i0 = 0; i0 <= 1; i0++) 
        {
            for (int i1 = 0; i1 <= 1; i1++) 
            {
                for (int i2 = 0; i2 <= 1; i2++) 
                {
                    for (int i3 = 0; i3 <= 1; i3++) 
                    {
                        for (int i4 = 0; i4 <= 1; i4++) 
                        {
                            for (int i5 = 0; i5 <= 1; i5++) 
                            {
                                for (int i6 = 0; i6 <= 1; i6++) 
                                {
                                    int[] included = {
                                        i0, i1, i2, i3, i4, i5, i6
                                    };
                                    
                                    int totalCost = baseCost;

                                    String orderToppings = "";

                                    for (int i = 0; i < toppings.length; i++) 
                                    {
                                        if (included[i] == 1) 
                                        {
                                            if (!orderToppings.isEmpty()) 
                                            {
                                                orderToppings += ", ";
                                            }

                                            orderToppings += toppings[i];
                                            totalCost += price[i];
                                        }
                                    }

                                    count++;

                                    if (orderToppings.isEmpty()) 
                                    {
                                        System.out.printf("%d: Hot dog in bun | $%.2f%n", 
                                        count, totalCost / 100.0);
                                    } 
                                    else 
                                    {
                                        System.out.printf("%d: Hot dog in bun with %s | $%.2f%n", 
                                        count, orderToppings, totalCost / 100.0);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        return count;
   }
   
   /*
    * Constructs a HotDog object and calls the print menu method
    */
   public static void main(String [] args) 
   {
      HotDog obj = new HotDog();
      long count = obj.printMenu();

      assert count == 128;
   }
} 