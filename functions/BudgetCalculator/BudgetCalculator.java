import com.catalyst.Context;
import com.catalyst.basic.BasicIO;
import com.catalyst.basic.ZCFunction;

import java.util.logging.Logger;
import java.util.logging.Level;

public class BudgetCalculator implements ZCFunction {

    private static final Logger LOGGER =
            Logger.getLogger(BudgetCalculator.class.getName());

    @Override
    public void runner(Context context, BasicIO basicIO) throws Exception {

        try {
            Object budgetObj = basicIO.getParameter("budget");
            String budgetParam = budgetObj != null ? budgetObj.toString() : "0";

            double budget = Double.parseDouble(budgetParam);

            double tax = budget * 0.18;
            double total = budget + tax;

            String responseJson =
                    "{ \"tax\": " + tax + ", \"total\": " + total + " }";

            basicIO.setStatus(200);
            basicIO.write(responseJson);


        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error in BudgetCalculator", e);
            basicIO.setStatus(500);
            basicIO.write("{\"error\":\"Internal Server Error\"}");
        }
    }
}
