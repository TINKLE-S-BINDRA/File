import static org.junit.jupiter.api.Assertions.*;

import com.example.example.model.InterestProjection;
import com.example.example.model.SavingsRecord;
import org.junit.jupiter.api.Test;

public class ModelTests {

    // Tests for SavingsRecord
    @Test
    public void testSavingsRecordDefaultConstructorAndSetters() {
        SavingsRecord record = new SavingsRecord();
        // Set values
        record.setCustomerNumber(123L);
        record.setCustomerName("John Doe");
        record.setCustomerDeposit(1000.50);
        record.setNumberOfYears(5);
        record.setSavingsType("Fixed");

        // Assert getters return correct values
        assertEquals(123L, record.getCustomerNumber());
        assertEquals("John Doe", record.getCustomerName());
        assertEquals(1000.50, record.getCustomerDeposit());
        assertEquals(5, record.getNumberOfYears());
        assertEquals("Fixed", record.getSavingsType());
    }

    @Test
    public void testSavingsRecordParameterizedConstructor() {
        SavingsRecord record = new SavingsRecord(456L, "Alice", 2000.0, 10, "Savings");
        assertEquals(456L, record.getCustomerNumber());
        assertEquals("Alice", record.getCustomerName());
        assertEquals(2000.0, record.getCustomerDeposit());
        assertEquals(10, record.getNumberOfYears());
        assertEquals("Savings", record.getSavingsType());
    }

    @Test
    public void testSavingsRecordSetAndGetCustomerNumber() {
        SavingsRecord record = new SavingsRecord();
        record.setCustomerNumber(789L);
        assertEquals(789L, record.getCustomerNumber());
    }

    @Test
    public void testSavingsRecordSetAndGetCustomerName() {
        SavingsRecord record = new SavingsRecord();
        record.setCustomerName("Bob");
        assertEquals("Bob", record.getCustomerName());
    }

    @Test
    public void testSavingsRecordSetAndGetCustomerDeposit() {
        SavingsRecord record = new SavingsRecord();
        record.setCustomerDeposit(1500.75);
        assertEquals(1500.75, record.getCustomerDeposit());
    }

    @Test
    public void testSavingsRecordSetAndGetNumberOfYears() {
        SavingsRecord record = new SavingsRecord();
        record.setNumberOfYears(3);
        assertEquals(3, record.getNumberOfYears());
    }

    @Test
    public void testSavingsRecordSetAndGetSavingsType() {
        SavingsRecord record = new SavingsRecord();
        record.setSavingsType("Retirement");
        assertEquals("Retirement", record.getSavingsType());
    }

    // Tests for InterestProjection
    @Test
    public void testInterestProjectionConstructorAndGetters() {
        InterestProjection projection = new InterestProjection(2024, 10000.0, 500.0, 10500.0);
        assertEquals(2024, projection.getYear());
        assertEquals(10000.0, projection.getStartingAmount());
        assertEquals(500.0, projection.getInterest());
        assertEquals(10500.0, projection.getEndBalance());
    }

    @Test
    public void testInterestProjectionSettersAndGetters() {
        InterestProjection projection = new InterestProjection(2024, 10000.0, 500.0, 10500.0);
        // Since your class only has constructor and getters, tests focus on getters
        assertEquals(2024, projection.getYear());
        assertEquals(10000.0, projection.getStartingAmount());
        assertEquals(500.0, projection.getInterest());
        assertEquals(10500.0, projection.getEndBalance());
    }

    // Additional tests can be added for edge cases if needed
}