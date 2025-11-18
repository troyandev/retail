package com.troyandev.retail.core.adapter.image;

import lombok.extern.slf4j.Slf4j;

import java.time.Duration;
import java.util.Optional;

import com.troyandev.retail.core.application.image.ImageExtSvc;
import com.troyandev.retail.core.application.image.ImageUrl;
import com.troyandev.retail.core.domain.model.image.ImageKey;

import software.amazon.awssdk.auth.credentials.AwsCredentialsProvider;
import software.amazon.awssdk.awscore.exception.AwsServiceException;
import software.amazon.awssdk.core.exception.SdkClientException;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;
import software.amazon.awssdk.services.s3.presigner.S3Presigner;
import software.amazon.awssdk.services.s3.presigner.model.GetObjectPresignRequest;

@Slf4j
public class ImageExtServiceImpl implements ImageExtSvc {

  private final String bucketName;

  private final Integer presignUrlDurationInMinutes;

  private final S3Client s3Client;
  private final S3Presigner s3Presigner;

  public ImageExtServiceImpl(
      AwsCredentialsProvider credentialsProvider,
      String bucketName,
      Integer presignUrlDurationInMinutes) {

    this.bucketName = bucketName;
    this.presignUrlDurationInMinutes = presignUrlDurationInMinutes;

    this.s3Client =
        S3Client.builder()
            .region(Region.EU_CENTRAL_1) // Set your region
            .credentialsProvider(credentialsProvider)
            .build();

    this.s3Presigner = S3Presigner.builder().region(Region.EU_CENTRAL_1).build();
  }

  @Override
  public Optional<ImageKey> saveImage(byte[] bytes) {

    try {

      ImageKey imageKey = new ImageKey();

      PutObjectRequest putObjectRequest =
          PutObjectRequest.builder().bucket(bucketName).key(imageKey.value()).build();

      s3Client.putObject(putObjectRequest, RequestBody.fromBytes(bytes));

      return Optional.of(imageKey);

    } catch (AwsServiceException | SdkClientException e) {
      log.error("", e);
      return Optional.empty();
    }
  }

  @Override
  public Optional<ImageUrl> getImageUrl(ImageKey imageKey) {

    if (imageKey == null) {
      return Optional.empty();
    }

    GetObjectPresignRequest presignRequest =
        GetObjectPresignRequest.builder()
            .getObjectRequest(builder -> builder.bucket(bucketName).key(imageKey.value()))
            .signatureDuration(Duration.ofMinutes(presignUrlDurationInMinutes))
            .build();

    return Optional.of(new ImageUrl(s3Presigner.presignGetObject(presignRequest).url().toString()));
  }
}
