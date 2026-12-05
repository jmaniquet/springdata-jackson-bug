package org.jmaniquet.contrib.springdata.jackson.bug.bool;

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

@WebMvcTest(controllers = BooleanController.class)
class BooleanControllerTest {

    @Autowired
    private MockMvcTester mvc;

    @MockitoBean
    protected BooleanService service;

    @ParameterizedTest
    @ValueSource(strings = {
    		"""
    		{
    			"booleanPrimitive": true,
    			"booleanObject": true
    		}
    		""",
    		"""
    		{
    			"booleanPrimitive": "true",
    			"booleanObject": "true"
    		}
    		"""
    })
    void withNonDefaultValues(String json) {
        mvc.post()
            .uri("/boolean/no-lombok")
            .contentType(APPLICATION_JSON)
            .content(json)
            .exchange()
            .assertThat()
            .hasStatusOk();

        verify(service).doNothing(assertArg(verifyNonDefaultValues()));
    }

    private Consumer<BooleanDto> verifyNonDefaultValues() {
        return dto -> assertSoftly(softly -> {
            softly.assertThat(dto.isBooleanPrimitive()).isTrue();
            softly.assertThat(dto.getBooleanObject()).isTrue();
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {
    		"""
    		{
    			"booleanPrimitive": false,
    			"booleanObject": null
    		}
    		""",
    		"""
    		{
    			"booleanPrimitive": "false",
    			"booleanObject": "null"
    		}
    		"""
    })
    void withDefaultValues(String json) {
        mvc.post()
            .uri("/boolean/no-lombok")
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
        			"booleanPrimitive": null,
        			"booleanObject": null
        		}
        		""");
    }

    private void testWithMissingOrNullProperty(String content) {
        mvc.post()
            .uri("/boolean/no-lombok")
            .contentType(APPLICATION_JSON)
            .content(content)
            .exchange()
            .assertThat()
            .hasStatusOk();

        verify(service).doNothing(assertArg(verifyDefaultValues()));
    }

    private Consumer<BooleanDto> verifyDefaultValues() {
        return dto -> assertSoftly(softly -> {
            softly.assertThat(dto.isBooleanPrimitive()).isFalse();
            softly.assertThat(dto.getBooleanObject()).isNull();
        });
    }
}
