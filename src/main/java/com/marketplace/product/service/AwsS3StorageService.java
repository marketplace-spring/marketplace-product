package com.marketplace.product.service;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.BucketAlreadyOwnedByYouException;
import software.amazon.awssdk.services.s3.model.CreateBucketRequest;
import software.amazon.awssdk.services.s3.model.PutBucketPolicyRequest;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;

@Service
public class AwsS3StorageService {

    @Value("${aws.s3.endpoint}")
    private String endpoint;

    @Value("${aws.s3.publicEndpoint}")
    private String publicEndpoint;

    @Value("${aws.s3.bucket-name}")
    private String bucketName;

    @Value("${aws.s3.region}")
    private String region;

    @Value("${aws.s3.access-key}")
    private String accessKey;

    @Value("${aws.s3.secret-key}")
    private String secretKey;

    private S3Client s3Client;


    @PostConstruct
    private void init() {
        this.s3Client = S3Client.builder()
                .region(Region.of(region))
                .endpointOverride(java.net.URI.create(endpoint)) // MinIO endpoint
                .credentialsProvider(StaticCredentialsProvider.create(AwsBasicCredentials.create(accessKey, secretKey)))
                .forcePathStyle(true) // MinIO important
                .build();
        try {
            s3Client.createBucket(CreateBucketRequest.builder().bucket(bucketName).build());
            String bucketPolicyJson = String.format(
                    "{\n" +
                    "  \"Version\": \"2012-10-17\",\n" +
                    "  \"Statement\": [\n" +
                    "    {\n" +
                    "      \"Effect\": \"Allow\",\n" +
                    "      \"Principal\": {\"AWS\": [\"*\"]},\n" + // Herkese açık "*"
                    "      \"Action\": [\"s3:GetObject\"],\n" + // Objeleri okuma izni
                    "      \"Resource\": [\"arn:aws:s3:::%s/*\"]\n" + // bütün objeler
                    "    }\n" +
                    "  ]\n" +
                    "}", bucketName);
            s3Client.putBucketPolicy(builder -> builder.bucket(bucketName).policy(bucketPolicyJson).build());
        } catch (BucketAlreadyOwnedByYouException e) {
            System.out.println("Bucket already owned by you"+e.getMessage());
        }
    }

    public URI putObject(InputStream inputStream, String contentType, String path) {
        try {
            s3Client.putObject(PutObjectRequest.builder()
                    .bucket(bucketName)
                    .key(path)
                    .contentType(contentType)
                    .build(), RequestBody.fromInputStream(inputStream, inputStream.available()));
            return getFileUrl(path);
        } catch (IOException e) {
            throw new RuntimeException("Error uploading file to S3: " + e.getMessage(), e);
        }
    }

    private URI getFileUrl(String key) {
        return URI.create(String.format("%s/%s%s", publicEndpoint, bucketName, key));
    }
}
