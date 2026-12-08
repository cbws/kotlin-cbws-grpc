package cloud.cbws.api.service_management.service_control.v1alpha1;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * The API a service producer calls to run its service on the platform: it
 * checks and reports the operations its consumers make, debits rate limits,
 * and gets credentials for its service agents in consumer projects.
 * </pre>
 */
@io.grpc.stub.annotations.GrpcGenerated
public final class ServiceControlServiceGrpc {

  private ServiceControlServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "cbws.service_management.service_control.v1alpha1.ServiceControlService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.service_management.service_control.v1alpha1.CheckOperationRequest,
      cloud.cbws.api.service_management.service_control.v1alpha1.CheckOperationResponse> getCheckOperationMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CheckOperation",
      requestType = cloud.cbws.api.service_management.service_control.v1alpha1.CheckOperationRequest.class,
      responseType = cloud.cbws.api.service_management.service_control.v1alpha1.CheckOperationResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.service_management.service_control.v1alpha1.CheckOperationRequest,
      cloud.cbws.api.service_management.service_control.v1alpha1.CheckOperationResponse> getCheckOperationMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.service_management.service_control.v1alpha1.CheckOperationRequest, cloud.cbws.api.service_management.service_control.v1alpha1.CheckOperationResponse> getCheckOperationMethod;
    if ((getCheckOperationMethod = ServiceControlServiceGrpc.getCheckOperationMethod) == null) {
      synchronized (ServiceControlServiceGrpc.class) {
        if ((getCheckOperationMethod = ServiceControlServiceGrpc.getCheckOperationMethod) == null) {
          ServiceControlServiceGrpc.getCheckOperationMethod = getCheckOperationMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.service_management.service_control.v1alpha1.CheckOperationRequest, cloud.cbws.api.service_management.service_control.v1alpha1.CheckOperationResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CheckOperation"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.service_management.service_control.v1alpha1.CheckOperationRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.service_management.service_control.v1alpha1.CheckOperationResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ServiceControlServiceMethodDescriptorSupplier("CheckOperation"))
              .build();
        }
      }
    }
    return getCheckOperationMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.service_management.service_control.v1alpha1.ReportOperationRequest,
      cloud.cbws.api.service_management.service_control.v1alpha1.ReportOperationResponse> getReportOperationMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ReportOperation",
      requestType = cloud.cbws.api.service_management.service_control.v1alpha1.ReportOperationRequest.class,
      responseType = cloud.cbws.api.service_management.service_control.v1alpha1.ReportOperationResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.service_management.service_control.v1alpha1.ReportOperationRequest,
      cloud.cbws.api.service_management.service_control.v1alpha1.ReportOperationResponse> getReportOperationMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.service_management.service_control.v1alpha1.ReportOperationRequest, cloud.cbws.api.service_management.service_control.v1alpha1.ReportOperationResponse> getReportOperationMethod;
    if ((getReportOperationMethod = ServiceControlServiceGrpc.getReportOperationMethod) == null) {
      synchronized (ServiceControlServiceGrpc.class) {
        if ((getReportOperationMethod = ServiceControlServiceGrpc.getReportOperationMethod) == null) {
          ServiceControlServiceGrpc.getReportOperationMethod = getReportOperationMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.service_management.service_control.v1alpha1.ReportOperationRequest, cloud.cbws.api.service_management.service_control.v1alpha1.ReportOperationResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ReportOperation"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.service_management.service_control.v1alpha1.ReportOperationRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.service_management.service_control.v1alpha1.ReportOperationResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ServiceControlServiceMethodDescriptorSupplier("ReportOperation"))
              .build();
        }
      }
    }
    return getReportOperationMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.service_management.service_control.v1alpha1.AllocateOperationRequest,
      cloud.cbws.api.service_management.service_control.v1alpha1.AllocateOperationResponse> getAllocateOperationMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "AllocateOperation",
      requestType = cloud.cbws.api.service_management.service_control.v1alpha1.AllocateOperationRequest.class,
      responseType = cloud.cbws.api.service_management.service_control.v1alpha1.AllocateOperationResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.service_management.service_control.v1alpha1.AllocateOperationRequest,
      cloud.cbws.api.service_management.service_control.v1alpha1.AllocateOperationResponse> getAllocateOperationMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.service_management.service_control.v1alpha1.AllocateOperationRequest, cloud.cbws.api.service_management.service_control.v1alpha1.AllocateOperationResponse> getAllocateOperationMethod;
    if ((getAllocateOperationMethod = ServiceControlServiceGrpc.getAllocateOperationMethod) == null) {
      synchronized (ServiceControlServiceGrpc.class) {
        if ((getAllocateOperationMethod = ServiceControlServiceGrpc.getAllocateOperationMethod) == null) {
          ServiceControlServiceGrpc.getAllocateOperationMethod = getAllocateOperationMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.service_management.service_control.v1alpha1.AllocateOperationRequest, cloud.cbws.api.service_management.service_control.v1alpha1.AllocateOperationResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "AllocateOperation"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.service_management.service_control.v1alpha1.AllocateOperationRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.service_management.service_control.v1alpha1.AllocateOperationResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ServiceControlServiceMethodDescriptorSupplier("AllocateOperation"))
              .build();
        }
      }
    }
    return getAllocateOperationMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.service_management.service_control.v1alpha1.GenerateAccessTokenRequest,
      cloud.cbws.api.service_management.service_control.v1alpha1.GenerateAccessTokenResponse> getGenerateAccessTokenMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GenerateAccessToken",
      requestType = cloud.cbws.api.service_management.service_control.v1alpha1.GenerateAccessTokenRequest.class,
      responseType = cloud.cbws.api.service_management.service_control.v1alpha1.GenerateAccessTokenResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.service_management.service_control.v1alpha1.GenerateAccessTokenRequest,
      cloud.cbws.api.service_management.service_control.v1alpha1.GenerateAccessTokenResponse> getGenerateAccessTokenMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.service_management.service_control.v1alpha1.GenerateAccessTokenRequest, cloud.cbws.api.service_management.service_control.v1alpha1.GenerateAccessTokenResponse> getGenerateAccessTokenMethod;
    if ((getGenerateAccessTokenMethod = ServiceControlServiceGrpc.getGenerateAccessTokenMethod) == null) {
      synchronized (ServiceControlServiceGrpc.class) {
        if ((getGenerateAccessTokenMethod = ServiceControlServiceGrpc.getGenerateAccessTokenMethod) == null) {
          ServiceControlServiceGrpc.getGenerateAccessTokenMethod = getGenerateAccessTokenMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.service_management.service_control.v1alpha1.GenerateAccessTokenRequest, cloud.cbws.api.service_management.service_control.v1alpha1.GenerateAccessTokenResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GenerateAccessToken"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.service_management.service_control.v1alpha1.GenerateAccessTokenRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.service_management.service_control.v1alpha1.GenerateAccessTokenResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ServiceControlServiceMethodDescriptorSupplier("GenerateAccessToken"))
              .build();
        }
      }
    }
    return getGenerateAccessTokenMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.service_management.service_control.v1alpha1.GenerateIdTokenRequest,
      cloud.cbws.api.service_management.service_control.v1alpha1.GenerateIdTokenResponse> getGenerateIdTokenMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GenerateIdToken",
      requestType = cloud.cbws.api.service_management.service_control.v1alpha1.GenerateIdTokenRequest.class,
      responseType = cloud.cbws.api.service_management.service_control.v1alpha1.GenerateIdTokenResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.service_management.service_control.v1alpha1.GenerateIdTokenRequest,
      cloud.cbws.api.service_management.service_control.v1alpha1.GenerateIdTokenResponse> getGenerateIdTokenMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.service_management.service_control.v1alpha1.GenerateIdTokenRequest, cloud.cbws.api.service_management.service_control.v1alpha1.GenerateIdTokenResponse> getGenerateIdTokenMethod;
    if ((getGenerateIdTokenMethod = ServiceControlServiceGrpc.getGenerateIdTokenMethod) == null) {
      synchronized (ServiceControlServiceGrpc.class) {
        if ((getGenerateIdTokenMethod = ServiceControlServiceGrpc.getGenerateIdTokenMethod) == null) {
          ServiceControlServiceGrpc.getGenerateIdTokenMethod = getGenerateIdTokenMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.service_management.service_control.v1alpha1.GenerateIdTokenRequest, cloud.cbws.api.service_management.service_control.v1alpha1.GenerateIdTokenResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GenerateIdToken"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.service_management.service_control.v1alpha1.GenerateIdTokenRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.service_management.service_control.v1alpha1.GenerateIdTokenResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ServiceControlServiceMethodDescriptorSupplier("GenerateIdToken"))
              .build();
        }
      }
    }
    return getGenerateIdTokenMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.service_management.service_control.v1alpha1.SignJwtRequest,
      cloud.cbws.api.service_management.service_control.v1alpha1.SignJwtResponse> getSignJwtMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SignJwt",
      requestType = cloud.cbws.api.service_management.service_control.v1alpha1.SignJwtRequest.class,
      responseType = cloud.cbws.api.service_management.service_control.v1alpha1.SignJwtResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.service_management.service_control.v1alpha1.SignJwtRequest,
      cloud.cbws.api.service_management.service_control.v1alpha1.SignJwtResponse> getSignJwtMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.service_management.service_control.v1alpha1.SignJwtRequest, cloud.cbws.api.service_management.service_control.v1alpha1.SignJwtResponse> getSignJwtMethod;
    if ((getSignJwtMethod = ServiceControlServiceGrpc.getSignJwtMethod) == null) {
      synchronized (ServiceControlServiceGrpc.class) {
        if ((getSignJwtMethod = ServiceControlServiceGrpc.getSignJwtMethod) == null) {
          ServiceControlServiceGrpc.getSignJwtMethod = getSignJwtMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.service_management.service_control.v1alpha1.SignJwtRequest, cloud.cbws.api.service_management.service_control.v1alpha1.SignJwtResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SignJwt"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.service_management.service_control.v1alpha1.SignJwtRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.service_management.service_control.v1alpha1.SignJwtResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ServiceControlServiceMethodDescriptorSupplier("SignJwt"))
              .build();
        }
      }
    }
    return getSignJwtMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.service_management.service_control.v1alpha1.SignBlobRequest,
      cloud.cbws.api.service_management.service_control.v1alpha1.SignBlobResponse> getSignBlobMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SignBlob",
      requestType = cloud.cbws.api.service_management.service_control.v1alpha1.SignBlobRequest.class,
      responseType = cloud.cbws.api.service_management.service_control.v1alpha1.SignBlobResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.service_management.service_control.v1alpha1.SignBlobRequest,
      cloud.cbws.api.service_management.service_control.v1alpha1.SignBlobResponse> getSignBlobMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.service_management.service_control.v1alpha1.SignBlobRequest, cloud.cbws.api.service_management.service_control.v1alpha1.SignBlobResponse> getSignBlobMethod;
    if ((getSignBlobMethod = ServiceControlServiceGrpc.getSignBlobMethod) == null) {
      synchronized (ServiceControlServiceGrpc.class) {
        if ((getSignBlobMethod = ServiceControlServiceGrpc.getSignBlobMethod) == null) {
          ServiceControlServiceGrpc.getSignBlobMethod = getSignBlobMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.service_management.service_control.v1alpha1.SignBlobRequest, cloud.cbws.api.service_management.service_control.v1alpha1.SignBlobResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SignBlob"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.service_management.service_control.v1alpha1.SignBlobRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.service_management.service_control.v1alpha1.SignBlobResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ServiceControlServiceMethodDescriptorSupplier("SignBlob"))
              .build();
        }
      }
    }
    return getSignBlobMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static ServiceControlServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ServiceControlServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ServiceControlServiceStub>() {
        @java.lang.Override
        public ServiceControlServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ServiceControlServiceStub(channel, callOptions);
        }
      };
    return ServiceControlServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports all types of calls on the service
   */
  public static ServiceControlServiceBlockingV2Stub newBlockingV2Stub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ServiceControlServiceBlockingV2Stub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ServiceControlServiceBlockingV2Stub>() {
        @java.lang.Override
        public ServiceControlServiceBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ServiceControlServiceBlockingV2Stub(channel, callOptions);
        }
      };
    return ServiceControlServiceBlockingV2Stub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static ServiceControlServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ServiceControlServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ServiceControlServiceBlockingStub>() {
        @java.lang.Override
        public ServiceControlServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ServiceControlServiceBlockingStub(channel, callOptions);
        }
      };
    return ServiceControlServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static ServiceControlServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ServiceControlServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ServiceControlServiceFutureStub>() {
        @java.lang.Override
        public ServiceControlServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ServiceControlServiceFutureStub(channel, callOptions);
        }
      };
    return ServiceControlServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * The API a service producer calls to run its service on the platform: it
   * checks and reports the operations its consumers make, debits rate limits,
   * and gets credentials for its service agents in consumer projects.
   * </pre>
   */
  public interface AsyncService {

    /**
     * <pre>
     * Checks whether an operation may proceed: that the consumer project has
     * the service enabled and, for a caller-named consumer, that the caller
     * may attribute requests to it. Call it before executing the operation.
     * A refusal is returned as `check_errors` in a successful response, not
     * as an RPC error. The operation must not proceed when `check_errors` is
     * not empty.
     * Requires `Service/check` on the service.
     * </pre>
     */
    default void checkOperation(cloud.cbws.api.service_management.service_control.v1alpha1.CheckOperationRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.service_management.service_control.v1alpha1.CheckOperationResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCheckOperationMethod(), responseObserver);
    }

    /**
     * <pre>
     * Reports completed operations, with their metric values and log
     * entries. Call it after an operation is completed.
     * </pre>
     */
    default void reportOperation(cloud.cbws.api.service_management.service_control.v1alpha1.ReportOperationRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.service_management.service_control.v1alpha1.ReportOperationResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getReportOperationMethod(), responseObserver);
    }

    /**
     * <pre>
     * Atomically debits short-duration (rate-limit) quota metrics. Unlike
     * CheckOperation, it must be called for every guarded request and its
     * result must never be cached. See MetricCost for which metrics belong
     * here and which in CheckOperation.
     * On a server error, the caller must fail open and accept the request.
     * Requires `Service/check` on the service.
     * </pre>
     */
    default void allocateOperation(cloud.cbws.api.service_management.service_control.v1alpha1.AllocateOperationRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.service_management.service_control.v1alpha1.AllocateOperationResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getAllocateOperationMethod(), responseObserver);
    }

    /**
     * <pre>
     * Generates an OAuth 2.0 access token for the service agent in a consumer
     * project. Requires `Service/generateAccessToken` on the service.
     * The service must be enabled in the consumer project and have service
     * agents configured (Service.service_agent_role), or the call fails with
     * FAILED_PRECONDITION.
     * </pre>
     */
    default void generateAccessToken(cloud.cbws.api.service_management.service_control.v1alpha1.GenerateAccessTokenRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.service_management.service_control.v1alpha1.GenerateAccessTokenResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGenerateAccessTokenMethod(), responseObserver);
    }

    /**
     * <pre>
     * Generates an OpenID Connect ID token for the service agent in a consumer
     * project. Requires `Service/generateIdToken` on the service, under the
     * same preconditions as GenerateAccessToken.
     * </pre>
     */
    default void generateIdToken(cloud.cbws.api.service_management.service_control.v1alpha1.GenerateIdTokenRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.service_management.service_control.v1alpha1.GenerateIdTokenResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGenerateIdTokenMethod(), responseObserver);
    }

    /**
     * <pre>
     * Signs a JWT as the service agent in a consumer project. Requires
     * `Service/signJwt` on the service, under the same preconditions as
     * GenerateAccessToken.
     * </pre>
     */
    default void signJwt(cloud.cbws.api.service_management.service_control.v1alpha1.SignJwtRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.service_management.service_control.v1alpha1.SignJwtResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSignJwtMethod(), responseObserver);
    }

    /**
     * <pre>
     * Signs a blob as the service agent in a consumer project. Requires
     * `Service/signBlob` on the service, under the same preconditions as
     * GenerateAccessToken.
     * The platform chooses the signing key. A caller that must name the key
     * inside the signed bytes, such as an SSH certificate authority, compares
     * the returned key_id with the key it named and signs again on a mismatch.
     * </pre>
     */
    default void signBlob(cloud.cbws.api.service_management.service_control.v1alpha1.SignBlobRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.service_management.service_control.v1alpha1.SignBlobResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSignBlobMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service ServiceControlService.
   * <pre>
   * The API a service producer calls to run its service on the platform: it
   * checks and reports the operations its consumers make, debits rate limits,
   * and gets credentials for its service agents in consumer projects.
   * </pre>
   */
  public static abstract class ServiceControlServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return ServiceControlServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service ServiceControlService.
   * <pre>
   * The API a service producer calls to run its service on the platform: it
   * checks and reports the operations its consumers make, debits rate limits,
   * and gets credentials for its service agents in consumer projects.
   * </pre>
   */
  public static final class ServiceControlServiceStub
      extends io.grpc.stub.AbstractAsyncStub<ServiceControlServiceStub> {
    private ServiceControlServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ServiceControlServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ServiceControlServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * Checks whether an operation may proceed: that the consumer project has
     * the service enabled and, for a caller-named consumer, that the caller
     * may attribute requests to it. Call it before executing the operation.
     * A refusal is returned as `check_errors` in a successful response, not
     * as an RPC error. The operation must not proceed when `check_errors` is
     * not empty.
     * Requires `Service/check` on the service.
     * </pre>
     */
    public void checkOperation(cloud.cbws.api.service_management.service_control.v1alpha1.CheckOperationRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.service_management.service_control.v1alpha1.CheckOperationResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCheckOperationMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Reports completed operations, with their metric values and log
     * entries. Call it after an operation is completed.
     * </pre>
     */
    public void reportOperation(cloud.cbws.api.service_management.service_control.v1alpha1.ReportOperationRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.service_management.service_control.v1alpha1.ReportOperationResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getReportOperationMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Atomically debits short-duration (rate-limit) quota metrics. Unlike
     * CheckOperation, it must be called for every guarded request and its
     * result must never be cached. See MetricCost for which metrics belong
     * here and which in CheckOperation.
     * On a server error, the caller must fail open and accept the request.
     * Requires `Service/check` on the service.
     * </pre>
     */
    public void allocateOperation(cloud.cbws.api.service_management.service_control.v1alpha1.AllocateOperationRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.service_management.service_control.v1alpha1.AllocateOperationResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getAllocateOperationMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Generates an OAuth 2.0 access token for the service agent in a consumer
     * project. Requires `Service/generateAccessToken` on the service.
     * The service must be enabled in the consumer project and have service
     * agents configured (Service.service_agent_role), or the call fails with
     * FAILED_PRECONDITION.
     * </pre>
     */
    public void generateAccessToken(cloud.cbws.api.service_management.service_control.v1alpha1.GenerateAccessTokenRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.service_management.service_control.v1alpha1.GenerateAccessTokenResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGenerateAccessTokenMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Generates an OpenID Connect ID token for the service agent in a consumer
     * project. Requires `Service/generateIdToken` on the service, under the
     * same preconditions as GenerateAccessToken.
     * </pre>
     */
    public void generateIdToken(cloud.cbws.api.service_management.service_control.v1alpha1.GenerateIdTokenRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.service_management.service_control.v1alpha1.GenerateIdTokenResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGenerateIdTokenMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Signs a JWT as the service agent in a consumer project. Requires
     * `Service/signJwt` on the service, under the same preconditions as
     * GenerateAccessToken.
     * </pre>
     */
    public void signJwt(cloud.cbws.api.service_management.service_control.v1alpha1.SignJwtRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.service_management.service_control.v1alpha1.SignJwtResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSignJwtMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Signs a blob as the service agent in a consumer project. Requires
     * `Service/signBlob` on the service, under the same preconditions as
     * GenerateAccessToken.
     * The platform chooses the signing key. A caller that must name the key
     * inside the signed bytes, such as an SSH certificate authority, compares
     * the returned key_id with the key it named and signs again on a mismatch.
     * </pre>
     */
    public void signBlob(cloud.cbws.api.service_management.service_control.v1alpha1.SignBlobRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.service_management.service_control.v1alpha1.SignBlobResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSignBlobMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service ServiceControlService.
   * <pre>
   * The API a service producer calls to run its service on the platform: it
   * checks and reports the operations its consumers make, debits rate limits,
   * and gets credentials for its service agents in consumer projects.
   * </pre>
   */
  public static final class ServiceControlServiceBlockingV2Stub
      extends io.grpc.stub.AbstractBlockingStub<ServiceControlServiceBlockingV2Stub> {
    private ServiceControlServiceBlockingV2Stub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ServiceControlServiceBlockingV2Stub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ServiceControlServiceBlockingV2Stub(channel, callOptions);
    }

    /**
     * <pre>
     * Checks whether an operation may proceed: that the consumer project has
     * the service enabled and, for a caller-named consumer, that the caller
     * may attribute requests to it. Call it before executing the operation.
     * A refusal is returned as `check_errors` in a successful response, not
     * as an RPC error. The operation must not proceed when `check_errors` is
     * not empty.
     * Requires `Service/check` on the service.
     * </pre>
     */
    public cloud.cbws.api.service_management.service_control.v1alpha1.CheckOperationResponse checkOperation(cloud.cbws.api.service_management.service_control.v1alpha1.CheckOperationRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getCheckOperationMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Reports completed operations, with their metric values and log
     * entries. Call it after an operation is completed.
     * </pre>
     */
    public cloud.cbws.api.service_management.service_control.v1alpha1.ReportOperationResponse reportOperation(cloud.cbws.api.service_management.service_control.v1alpha1.ReportOperationRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getReportOperationMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Atomically debits short-duration (rate-limit) quota metrics. Unlike
     * CheckOperation, it must be called for every guarded request and its
     * result must never be cached. See MetricCost for which metrics belong
     * here and which in CheckOperation.
     * On a server error, the caller must fail open and accept the request.
     * Requires `Service/check` on the service.
     * </pre>
     */
    public cloud.cbws.api.service_management.service_control.v1alpha1.AllocateOperationResponse allocateOperation(cloud.cbws.api.service_management.service_control.v1alpha1.AllocateOperationRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getAllocateOperationMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Generates an OAuth 2.0 access token for the service agent in a consumer
     * project. Requires `Service/generateAccessToken` on the service.
     * The service must be enabled in the consumer project and have service
     * agents configured (Service.service_agent_role), or the call fails with
     * FAILED_PRECONDITION.
     * </pre>
     */
    public cloud.cbws.api.service_management.service_control.v1alpha1.GenerateAccessTokenResponse generateAccessToken(cloud.cbws.api.service_management.service_control.v1alpha1.GenerateAccessTokenRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getGenerateAccessTokenMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Generates an OpenID Connect ID token for the service agent in a consumer
     * project. Requires `Service/generateIdToken` on the service, under the
     * same preconditions as GenerateAccessToken.
     * </pre>
     */
    public cloud.cbws.api.service_management.service_control.v1alpha1.GenerateIdTokenResponse generateIdToken(cloud.cbws.api.service_management.service_control.v1alpha1.GenerateIdTokenRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getGenerateIdTokenMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Signs a JWT as the service agent in a consumer project. Requires
     * `Service/signJwt` on the service, under the same preconditions as
     * GenerateAccessToken.
     * </pre>
     */
    public cloud.cbws.api.service_management.service_control.v1alpha1.SignJwtResponse signJwt(cloud.cbws.api.service_management.service_control.v1alpha1.SignJwtRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getSignJwtMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Signs a blob as the service agent in a consumer project. Requires
     * `Service/signBlob` on the service, under the same preconditions as
     * GenerateAccessToken.
     * The platform chooses the signing key. A caller that must name the key
     * inside the signed bytes, such as an SSH certificate authority, compares
     * the returned key_id with the key it named and signs again on a mismatch.
     * </pre>
     */
    public cloud.cbws.api.service_management.service_control.v1alpha1.SignBlobResponse signBlob(cloud.cbws.api.service_management.service_control.v1alpha1.SignBlobRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getSignBlobMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do limited synchronous rpc calls to service ServiceControlService.
   * <pre>
   * The API a service producer calls to run its service on the platform: it
   * checks and reports the operations its consumers make, debits rate limits,
   * and gets credentials for its service agents in consumer projects.
   * </pre>
   */
  public static final class ServiceControlServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<ServiceControlServiceBlockingStub> {
    private ServiceControlServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ServiceControlServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ServiceControlServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * Checks whether an operation may proceed: that the consumer project has
     * the service enabled and, for a caller-named consumer, that the caller
     * may attribute requests to it. Call it before executing the operation.
     * A refusal is returned as `check_errors` in a successful response, not
     * as an RPC error. The operation must not proceed when `check_errors` is
     * not empty.
     * Requires `Service/check` on the service.
     * </pre>
     */
    public cloud.cbws.api.service_management.service_control.v1alpha1.CheckOperationResponse checkOperation(cloud.cbws.api.service_management.service_control.v1alpha1.CheckOperationRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCheckOperationMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Reports completed operations, with their metric values and log
     * entries. Call it after an operation is completed.
     * </pre>
     */
    public cloud.cbws.api.service_management.service_control.v1alpha1.ReportOperationResponse reportOperation(cloud.cbws.api.service_management.service_control.v1alpha1.ReportOperationRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getReportOperationMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Atomically debits short-duration (rate-limit) quota metrics. Unlike
     * CheckOperation, it must be called for every guarded request and its
     * result must never be cached. See MetricCost for which metrics belong
     * here and which in CheckOperation.
     * On a server error, the caller must fail open and accept the request.
     * Requires `Service/check` on the service.
     * </pre>
     */
    public cloud.cbws.api.service_management.service_control.v1alpha1.AllocateOperationResponse allocateOperation(cloud.cbws.api.service_management.service_control.v1alpha1.AllocateOperationRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getAllocateOperationMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Generates an OAuth 2.0 access token for the service agent in a consumer
     * project. Requires `Service/generateAccessToken` on the service.
     * The service must be enabled in the consumer project and have service
     * agents configured (Service.service_agent_role), or the call fails with
     * FAILED_PRECONDITION.
     * </pre>
     */
    public cloud.cbws.api.service_management.service_control.v1alpha1.GenerateAccessTokenResponse generateAccessToken(cloud.cbws.api.service_management.service_control.v1alpha1.GenerateAccessTokenRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGenerateAccessTokenMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Generates an OpenID Connect ID token for the service agent in a consumer
     * project. Requires `Service/generateIdToken` on the service, under the
     * same preconditions as GenerateAccessToken.
     * </pre>
     */
    public cloud.cbws.api.service_management.service_control.v1alpha1.GenerateIdTokenResponse generateIdToken(cloud.cbws.api.service_management.service_control.v1alpha1.GenerateIdTokenRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGenerateIdTokenMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Signs a JWT as the service agent in a consumer project. Requires
     * `Service/signJwt` on the service, under the same preconditions as
     * GenerateAccessToken.
     * </pre>
     */
    public cloud.cbws.api.service_management.service_control.v1alpha1.SignJwtResponse signJwt(cloud.cbws.api.service_management.service_control.v1alpha1.SignJwtRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSignJwtMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Signs a blob as the service agent in a consumer project. Requires
     * `Service/signBlob` on the service, under the same preconditions as
     * GenerateAccessToken.
     * The platform chooses the signing key. A caller that must name the key
     * inside the signed bytes, such as an SSH certificate authority, compares
     * the returned key_id with the key it named and signs again on a mismatch.
     * </pre>
     */
    public cloud.cbws.api.service_management.service_control.v1alpha1.SignBlobResponse signBlob(cloud.cbws.api.service_management.service_control.v1alpha1.SignBlobRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSignBlobMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service ServiceControlService.
   * <pre>
   * The API a service producer calls to run its service on the platform: it
   * checks and reports the operations its consumers make, debits rate limits,
   * and gets credentials for its service agents in consumer projects.
   * </pre>
   */
  public static final class ServiceControlServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<ServiceControlServiceFutureStub> {
    private ServiceControlServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ServiceControlServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ServiceControlServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * Checks whether an operation may proceed: that the consumer project has
     * the service enabled and, for a caller-named consumer, that the caller
     * may attribute requests to it. Call it before executing the operation.
     * A refusal is returned as `check_errors` in a successful response, not
     * as an RPC error. The operation must not proceed when `check_errors` is
     * not empty.
     * Requires `Service/check` on the service.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<cloud.cbws.api.service_management.service_control.v1alpha1.CheckOperationResponse> checkOperation(
        cloud.cbws.api.service_management.service_control.v1alpha1.CheckOperationRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCheckOperationMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Reports completed operations, with their metric values and log
     * entries. Call it after an operation is completed.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<cloud.cbws.api.service_management.service_control.v1alpha1.ReportOperationResponse> reportOperation(
        cloud.cbws.api.service_management.service_control.v1alpha1.ReportOperationRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getReportOperationMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Atomically debits short-duration (rate-limit) quota metrics. Unlike
     * CheckOperation, it must be called for every guarded request and its
     * result must never be cached. See MetricCost for which metrics belong
     * here and which in CheckOperation.
     * On a server error, the caller must fail open and accept the request.
     * Requires `Service/check` on the service.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<cloud.cbws.api.service_management.service_control.v1alpha1.AllocateOperationResponse> allocateOperation(
        cloud.cbws.api.service_management.service_control.v1alpha1.AllocateOperationRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getAllocateOperationMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Generates an OAuth 2.0 access token for the service agent in a consumer
     * project. Requires `Service/generateAccessToken` on the service.
     * The service must be enabled in the consumer project and have service
     * agents configured (Service.service_agent_role), or the call fails with
     * FAILED_PRECONDITION.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<cloud.cbws.api.service_management.service_control.v1alpha1.GenerateAccessTokenResponse> generateAccessToken(
        cloud.cbws.api.service_management.service_control.v1alpha1.GenerateAccessTokenRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGenerateAccessTokenMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Generates an OpenID Connect ID token for the service agent in a consumer
     * project. Requires `Service/generateIdToken` on the service, under the
     * same preconditions as GenerateAccessToken.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<cloud.cbws.api.service_management.service_control.v1alpha1.GenerateIdTokenResponse> generateIdToken(
        cloud.cbws.api.service_management.service_control.v1alpha1.GenerateIdTokenRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGenerateIdTokenMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Signs a JWT as the service agent in a consumer project. Requires
     * `Service/signJwt` on the service, under the same preconditions as
     * GenerateAccessToken.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<cloud.cbws.api.service_management.service_control.v1alpha1.SignJwtResponse> signJwt(
        cloud.cbws.api.service_management.service_control.v1alpha1.SignJwtRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSignJwtMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Signs a blob as the service agent in a consumer project. Requires
     * `Service/signBlob` on the service, under the same preconditions as
     * GenerateAccessToken.
     * The platform chooses the signing key. A caller that must name the key
     * inside the signed bytes, such as an SSH certificate authority, compares
     * the returned key_id with the key it named and signs again on a mismatch.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<cloud.cbws.api.service_management.service_control.v1alpha1.SignBlobResponse> signBlob(
        cloud.cbws.api.service_management.service_control.v1alpha1.SignBlobRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSignBlobMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_CHECK_OPERATION = 0;
  private static final int METHODID_REPORT_OPERATION = 1;
  private static final int METHODID_ALLOCATE_OPERATION = 2;
  private static final int METHODID_GENERATE_ACCESS_TOKEN = 3;
  private static final int METHODID_GENERATE_ID_TOKEN = 4;
  private static final int METHODID_SIGN_JWT = 5;
  private static final int METHODID_SIGN_BLOB = 6;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final AsyncService serviceImpl;
    private final int methodId;

    MethodHandlers(AsyncService serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_CHECK_OPERATION:
          serviceImpl.checkOperation((cloud.cbws.api.service_management.service_control.v1alpha1.CheckOperationRequest) request,
              (io.grpc.stub.StreamObserver<cloud.cbws.api.service_management.service_control.v1alpha1.CheckOperationResponse>) responseObserver);
          break;
        case METHODID_REPORT_OPERATION:
          serviceImpl.reportOperation((cloud.cbws.api.service_management.service_control.v1alpha1.ReportOperationRequest) request,
              (io.grpc.stub.StreamObserver<cloud.cbws.api.service_management.service_control.v1alpha1.ReportOperationResponse>) responseObserver);
          break;
        case METHODID_ALLOCATE_OPERATION:
          serviceImpl.allocateOperation((cloud.cbws.api.service_management.service_control.v1alpha1.AllocateOperationRequest) request,
              (io.grpc.stub.StreamObserver<cloud.cbws.api.service_management.service_control.v1alpha1.AllocateOperationResponse>) responseObserver);
          break;
        case METHODID_GENERATE_ACCESS_TOKEN:
          serviceImpl.generateAccessToken((cloud.cbws.api.service_management.service_control.v1alpha1.GenerateAccessTokenRequest) request,
              (io.grpc.stub.StreamObserver<cloud.cbws.api.service_management.service_control.v1alpha1.GenerateAccessTokenResponse>) responseObserver);
          break;
        case METHODID_GENERATE_ID_TOKEN:
          serviceImpl.generateIdToken((cloud.cbws.api.service_management.service_control.v1alpha1.GenerateIdTokenRequest) request,
              (io.grpc.stub.StreamObserver<cloud.cbws.api.service_management.service_control.v1alpha1.GenerateIdTokenResponse>) responseObserver);
          break;
        case METHODID_SIGN_JWT:
          serviceImpl.signJwt((cloud.cbws.api.service_management.service_control.v1alpha1.SignJwtRequest) request,
              (io.grpc.stub.StreamObserver<cloud.cbws.api.service_management.service_control.v1alpha1.SignJwtResponse>) responseObserver);
          break;
        case METHODID_SIGN_BLOB:
          serviceImpl.signBlob((cloud.cbws.api.service_management.service_control.v1alpha1.SignBlobRequest) request,
              (io.grpc.stub.StreamObserver<cloud.cbws.api.service_management.service_control.v1alpha1.SignBlobResponse>) responseObserver);
          break;
        default:
          throw new AssertionError();
      }
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public io.grpc.stub.StreamObserver<Req> invoke(
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        default:
          throw new AssertionError();
      }
    }
  }

  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
        .addMethod(
          getCheckOperationMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.service_management.service_control.v1alpha1.CheckOperationRequest,
              cloud.cbws.api.service_management.service_control.v1alpha1.CheckOperationResponse>(
                service, METHODID_CHECK_OPERATION)))
        .addMethod(
          getReportOperationMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.service_management.service_control.v1alpha1.ReportOperationRequest,
              cloud.cbws.api.service_management.service_control.v1alpha1.ReportOperationResponse>(
                service, METHODID_REPORT_OPERATION)))
        .addMethod(
          getAllocateOperationMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.service_management.service_control.v1alpha1.AllocateOperationRequest,
              cloud.cbws.api.service_management.service_control.v1alpha1.AllocateOperationResponse>(
                service, METHODID_ALLOCATE_OPERATION)))
        .addMethod(
          getGenerateAccessTokenMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.service_management.service_control.v1alpha1.GenerateAccessTokenRequest,
              cloud.cbws.api.service_management.service_control.v1alpha1.GenerateAccessTokenResponse>(
                service, METHODID_GENERATE_ACCESS_TOKEN)))
        .addMethod(
          getGenerateIdTokenMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.service_management.service_control.v1alpha1.GenerateIdTokenRequest,
              cloud.cbws.api.service_management.service_control.v1alpha1.GenerateIdTokenResponse>(
                service, METHODID_GENERATE_ID_TOKEN)))
        .addMethod(
          getSignJwtMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.service_management.service_control.v1alpha1.SignJwtRequest,
              cloud.cbws.api.service_management.service_control.v1alpha1.SignJwtResponse>(
                service, METHODID_SIGN_JWT)))
        .addMethod(
          getSignBlobMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.service_management.service_control.v1alpha1.SignBlobRequest,
              cloud.cbws.api.service_management.service_control.v1alpha1.SignBlobResponse>(
                service, METHODID_SIGN_BLOB)))
        .build();
  }

  private static abstract class ServiceControlServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    ServiceControlServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return cloud.cbws.api.service_management.service_control.v1alpha1.ServiceControlProto.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("ServiceControlService");
    }
  }

  private static final class ServiceControlServiceFileDescriptorSupplier
      extends ServiceControlServiceBaseDescriptorSupplier {
    ServiceControlServiceFileDescriptorSupplier() {}
  }

  private static final class ServiceControlServiceMethodDescriptorSupplier
      extends ServiceControlServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    ServiceControlServiceMethodDescriptorSupplier(java.lang.String methodName) {
      this.methodName = methodName;
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {
      return getServiceDescriptor().findMethodByName(methodName);
    }
  }

  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;

  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
    io.grpc.ServiceDescriptor result = serviceDescriptor;
    if (result == null) {
      synchronized (ServiceControlServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new ServiceControlServiceFileDescriptorSupplier())
              .addMethod(getCheckOperationMethod())
              .addMethod(getReportOperationMethod())
              .addMethod(getAllocateOperationMethod())
              .addMethod(getGenerateAccessTokenMethod())
              .addMethod(getGenerateIdTokenMethod())
              .addMethod(getSignJwtMethod())
              .addMethod(getSignBlobMethod())
              .build();
        }
      }
    }
    return result;
  }
}
