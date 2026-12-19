package com.infosec.double_columnar.controller;

import com.infosec.double_columnar.DoubleColumnarCipher;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cipher")
@CrossOrigin(origins = "*")
public class CipherController {

    // ENCRYPTION API
    @PostMapping("/encrypt")
    public String encrypt(@RequestBody CipherRequest request) {

        return DoubleColumnarCipher.encrypt(
                request.getText(),
                request.getKey1(),
                request.getKey2()
        );
    }

    // DECRYPTION API
    @PostMapping("/decrypt")
    public String decrypt(@RequestBody CipherRequest request) {

        return DoubleColumnarCipher.decrypt(
                request.getText(),
                request.getKey1(),
                request.getKey2()
        );
    }

    // REQUEST DATA
    public static class CipherRequest {

        private String text;
        private String key1;
        private String key2;

        public String getText() {
            return text;
        }

        public void setText(String text) {
            this.text = text;
        }

        public String getKey1() {
            return key1;
        }

        public void setKey1(String key1) {
            this.key1 = key1;
        }

        public String getKey2() {
            return key2;
        }

        public void setKey2(String key2) {
            this.key2 = key2;
        }
    }
}
