package com.matharsa.aws.storage;

import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.*;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.core.sync.ResponseTransformer;

import java.net.URI;
import java.nio.charset.StandardCharsets;

public class SapCloudStorageManager {

    // Assigning your specific isolated matrix port 8104 targeting LocalStack Cloud Simulator
    private static final String AWS_ENDPOINT = "http://localhost:8104";
    private static final String BUCKET_NAME = "sap-invoice-vault";
    private static final String FILE_KEY = "invoices/INV-2026-XYZ.txt";

    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("LAUNCHING CLOUD OBJECT STORE: Java -> Local AWS S3");
        System.out.println("Target API Proxy Endpoint: " + AWS_ENDPOINT);
        System.out.println("==================================================");

        // 1. Instantiate the S3 Client pointed directly to your port 8104 sandbox boundary
        try (S3Client s3Client = S3Client.builder()
                .endpointOverride(URI.create(AWS_ENDPOINT))
                .region(Region.US_EAST_1)
                .credentialsProvider(StaticCredentialsProvider.create(
                        AwsBasicCredentials.create("mock_aws_access_key", "mock_aws_secret_key")))
                .forcePathStyle(true) // Overrides default routing to handle local container streams smoothly
                .build()) {

            System.out.println("1. Cloud client handshake initialized. Creating storage sandbox bucket...");

            // 2. Provision a clean, isolated cloud storage container bucket
            CreateBucketRequest createBucketRequest = CreateBucketRequest.builder()
                    .bucket(BUCKET_NAME)
                    .build();
            s3Client.createBucket(createBucketRequest);
            System.out.println("2. SUCCESS: S3 Cloud Bucket container allocation complete: [" + BUCKET_NAME + "]");

            // 3. Formulate an enterprise document file text stream to upload to our bucket
            System.out.println("\n--- RUNNING WRITE STREAM: Uploading Asset to S3 Bucket ---");
            String invoiceContent = """
                ====================================================
                OFFICIAL CLOUD ASSET MANAGEMENT AUDIT RECORD
                Invoice Ref: INV-2026-XYZ | Client: Matharsa Corp
                Total Valuation: $185,200.00 USD
                Status: CONFIRMED and archived inside Cloud Container Vault.
                ====================================================
                """;

            PutObjectRequest putObjectRequest = PutObjectRequest.builder()
                    .bucket(BUCKET_NAME)
                    .key(FILE_KEY)
                    .contentType("text/plain")
                    .build();

            s3Client.putObject(putObjectRequest, RequestBody.fromString(invoiceContent, StandardCharsets.UTF_8));
            System.out.println("💾 Key Registered: Object uploaded successfully onto secure cloud path: " + FILE_KEY);

            // 4. Ingest and stream the asset back down instantly to prove data retention persistence
            System.out.println("\n--- RUNNING READ STREAM: Querying Cloud Storage Object ---");
            GetObjectRequest getObjectRequest = GetObjectRequest.builder()
                    .bucket(BUCKET_NAME)
                    .key(FILE_KEY)
                    .build();

            String downloadedContent = s3Client.getObject(getObjectRequest, ResponseTransformer.toBytes()).asUtf8String();
            System.out.println("🚀 [ASSET STREAM RETRIEVED FROM AWS S3 CLOUD VAULT]:");
            System.out.println(downloadedContent);

        } catch (Exception e) {
            System.err.println("\n❌ STORAGE OPERATION REFUSED: Could not reach AWS API structure on Port 8104.");
            System.err.println("REASON: Your local containerized LocalStack AWS cloud platform is not turned on yet.");
            System.err.println("SOLUTION: Next, we will drop a quick Docker run command line to spin up your AWS sandbox cloud!");
        }

        System.out.println("\n==================================================");
        System.out.println("PROCESS COMPLETED: Object storage trace closed.");
        System.out.println("==================================================");
    }
}
