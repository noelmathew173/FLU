package edu.sdmesa.cisc191;
import java.util.ArrayList;

/**
 * Responsibilities:
 * - Calculate statistics from recorded flu cases.
 * - Count cases by flu type, severity, ZIP code, and date.
 */
public class Statistics
{
    private ArrayList<FluCase> cases;

    public Statistics(ArrayList<FluCase> cases)
    {
        this.cases = cases;
    }

    // Calculate the total number of flu cases
    public int getTotalCases()
    {
        return cases.size();
    }

    // Count cases by flu type
    public int countByFluType(String fluType)
    {
        int count = 0;

        for (FluCase fluCase : cases)
        {
            if (fluCase.getFluType().equalsIgnoreCase(fluType))
            {
                count++;
            }
        }

        return count;
    }

    // Count cases by severity
    public int countBySeverity(String severity)
    {
        int count = 0;

        for (FluCase fluCase : cases)
        {
            if (fluCase.getSeverity().equalsIgnoreCase(severity))
            {
                count++;
            }
        }

        return count;
    }

    // Count cases by ZIP code
    public int countByZipCode(String zipCode)
    {
        int count = 0;

        for (FluCase fluCase : cases)
        {
            if (fluCase.getZipCode().equals(zipCode))
            {
                count++;
            }
        }

        return count;
    }

    // Count cases reported on a specific date
    public int countByDate(String date)
    {
        int count = 0;

        for (FluCase fluCase : cases)
        {
            if (fluCase.getDateReported().equals(date))
            {
                count++;
            }
        }

        return count;
    }
}

