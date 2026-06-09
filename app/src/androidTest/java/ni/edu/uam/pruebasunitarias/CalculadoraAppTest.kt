package ni.edu.uam.pruebasunitarias

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import org.junit.Rule
import org.junit.Test

class CalculadoraAppTest {
    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun pruebaSumaInterfaz() {
        composeTestRule.setContent {
            CalculadoraApp()
        }

        composeTestRule.onNodeWithText("Num 1").performTextInput("5")
        composeTestRule.onNodeWithText("Num 2").performTextInput("10")
        composeTestRule.onNodeWithText("Sumar").performClick()

        composeTestRule.onNodeWithText("Resultado: 15").assertIsDisplayed()
    }

    @Test
    fun pruebaRestaInterfaz() {
        composeTestRule.setContent {
            CalculadoraApp()
        }

        composeTestRule.onNodeWithText("Num 1").performTextInput("20")
        composeTestRule.onNodeWithText("Num 2").performTextInput("8")
        composeTestRule.onNodeWithText("Restar").performClick()

        composeTestRule.onNodeWithText("Resultado: 12").assertIsDisplayed()
    }
}
