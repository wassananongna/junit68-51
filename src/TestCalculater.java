import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class TestCalculator {

   
    @Test
    void testAdd() { // tc01
        Calculater calculator = new Calculater();
        int result = calculator.add(5, 3);
        assertEquals(8, result);
    }

    @Test
    void testSubtract() { // tc02
    	 Calculater calculator = new Calculater();
        int result = calculator.subtract(5, 3);
        assertEquals(2, result);
    }
   
    @Test
    @DisplayName("การคูณ: ตัวเลขบวกทั้งคู่ ควรได้ผลคูณที่ถูกต้อง")
    void testMultiply_PositiveNumbers() {
    	 Calculater calculator = new Calculater();
        int result = calculator.multiply(3, 4);
        assertEquals(12, result, "3 คูณ 4 ควรได้ 12");
    }

    @Test
    @DisplayName("การคูณ: คูณกับเลขติดลบ ควรได้ค่าติดลบ")
    void testMultiply_WithNegativeNumber() {
    	 Calculater calculator = new Calculater();
        assertEquals(-15, calculator.multiply(3, -5));
        assertEquals(15, calculator.multiply(-3, -5));
    }

    @Test
    @DisplayName("การคูณ: คูณกับศูนย์ ควรได้ศูนย์เสมอ")
    void testMultiply_WithZero() {
    	 Calculater calculator = new Calculater();
        assertEquals(0, calculator.multiply(10, 0));
        assertEquals(0, calculator.multiply(0, 10));
    }


    @Test
    @DisplayName("การหาร: ตัวเลขหารลงตัว ควรได้ผลหารที่ถูกต้อง")
    void testDivide_NormalCase() {
    	 Calculater calculator = new Calculater();
        int result = calculator.divide(10, 2);
        assertEquals(5, result);
    }

    @Test
    @DisplayName("การหาร: หารไม่ลงตัว ควรปัดเศษทิ้งตามหลักจำนวนเต็ม (int)")
    void testDivide_IntegerTruncation() {
    	 Calculater calculator = new Calculater();
        int result = calculator.divide(10, 3);
        assertEquals(3, result); // 10 / 3 ในชนิดข้อมูล int จะได้ 3
    }

    @Test
    @DisplayName("การหาร: ตัวหารเป็น 0 ควรโยน IllegalArgumentException พร้อมข้อความที่กำหนด")
    void testDivide_ByZero_ShouldThrowException() {
    	 Calculater calculator = new Calculater();
        // ตรวจสอบว่ามีการโยน Exception ชนิดที่ต้องการออกมาจริงหรือไม่
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> calculator.divide(10, 0)
        );

        // ตรวจสอบข้อความ Error Message เพิ่มเติม (ไม่บังคับ แต่แนะนำให้ทำ)
        assertEquals("Cannot divide by zero", exception.getMessage());
    }

}