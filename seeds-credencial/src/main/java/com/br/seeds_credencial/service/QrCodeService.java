package com.br.seeds_credencial.service;

import java.nio.file.FileSystem;
import java.nio.file.FileSystems;
import java.nio.file.Path;

import org.springframework.stereotype.Service;

import com.br.seeds_credencial.dto.UsuarioResponse;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;

@Service
public class QrCodeService {
    public String generateQrCode(UsuarioResponse us) {
        // Lógica para gerar o QR Code a partir dos dados fornecidos
        // Você pode usar uma biblioteca como ZXing para isso
        try {
            QRCodeWriter qr = new QRCodeWriter();
            BitMatrix mtx = qr.encode(us.getCode().toString(), BarcodeFormat.QR_CODE, 300, 300);

            Path path = FileSystems.getDefault().getPath(us.getCode() + ".png");
            MatrixToImageWriter.writeToPath(mtx, "PNG", path);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return "QRCodeGerado"; // Retorna o QR Code gerado (pode ser uma string ou um byte array, dependendo da implementação)
    }
}
