package org.jmaniquet.contrib.springdata.jackson.bug.integer;

import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.assertArg;
import static org.mockito.Mockito.verify;
import static org.springframework.http.MediaType.APPLICATION_JSON;

import java.util.function.Consumer;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.assertj.MockMvcTester;

@WebMvcTest(controllers = IntegerController.class)
class IntegerControllerTest {

    @Autowired
    private MockMvcTester mvc;

    @MockitoBean
    protected IntegerService service;

    @ParameterizedTest
    @ValueSource(strings = {
    		"""
    		{
    			"intPrimitive": 1,
    			"intObject": 1
    		}
    		""",
    		"""
    		{
    			"intPrimitive": "1",
    			"intObject": "1"
    		}
    		"""
    })
    void withNonDefaultValues(String json) {
        mvc.post()
            .uri("/integer/no-lombok")
            .contentType(APPLICATION_JSON)
            .content(json)
            .exchange()
            .assertThat()
            .hasStatusOk();

        verify(service).doNothing(assertArg(verifyNonDefaultValues()));
    }

    private Consumer<IntegerDto> verifyNonDefaultValues() {
        return dto -> assertSoftly(softly -> {
            softly.assertThat(dto.getIntPrimitive()).isEqualTo(1);
            softly.assertThat(dto.getIntObject()).isEqualTo(1);
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {
    		"""
    		{
    			"intPrimitive": 0,
    			"intObject": null
    		}
    		""",
    		"""
    		{
    			"intPrimitive": "0",
    			"intObject": "null"
    		}
    		"""
    })
    void withDefaultValues(String json) {
        mvc.post()
            .uri("/integer/no-lombok")
            .contentType(APPLICATION_JSON)
            .content(json)
            .exchange()
            .assertThat()
            .hasStatusOk();

        verify(service).doNothing(assertArg(verifyDefaultValues()));
    }

    @Test
    void withJsonMissingProperties() {
        testWithMissingOrNullProperty("{}");
    }

    @Test
    void withJsonNullProperties() {
        testWithMissingOrNullProperty(
        		"""
        		{
        			"intPrimitive": null,
        			"intObject": null
        		}
        		""");
    }

    private void testWithMissingOrNullProperty(String content) {
        mvc.post()
            .uri("/integer/no-lombok")
            .contentType(APPLICATION_JSON)
            .content(content)
            .exchange()
            .assertThat()
            .hasStatusOk();

        verify(service).doNothing(assertArg(verifyDefaultValues()));
    }

    private Consumer<IntegerDto> verifyDefaultValues() {
        return dto -> assertSoftly(softly -> {
            softly.assertThat(dto.getIntPrimitive()).isEqualTo(0);
            softly.assertThat(dto.getIntObject()).isNull();
        });
    }
}
