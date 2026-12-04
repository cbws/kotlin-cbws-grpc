package cloud.cbws.api.billing.v1alpha1;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * Manages which billing account an organization, folder, or project is explicitly billed
 * against, and resolves what a project is actually billed against once inheritance from its
 * folders and organization is taken into account. See
 * [BillingInfo][cbws.billing.v1alpha1.BillingInfo].
 * </pre>
 */
@io.grpc.stub.annotations.GrpcGenerated
public final class BillingInfoServiceGrpc {

  private BillingInfoServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "cbws.billing.v1alpha1.BillingInfoService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.billing.v1alpha1.GetBillingInfoRequest,
      cloud.cbws.api.billing.v1alpha1.BillingInfo> getGetBillingInfoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetBillingInfo",
      requestType = cloud.cbws.api.billing.v1alpha1.GetBillingInfoRequest.class,
      responseType = cloud.cbws.api.billing.v1alpha1.BillingInfo.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.billing.v1alpha1.GetBillingInfoRequest,
      cloud.cbws.api.billing.v1alpha1.BillingInfo> getGetBillingInfoMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.billing.v1alpha1.GetBillingInfoRequest, cloud.cbws.api.billing.v1alpha1.BillingInfo> getGetBillingInfoMethod;
    if ((getGetBillingInfoMethod = BillingInfoServiceGrpc.getGetBillingInfoMethod) == null) {
      synchronized (BillingInfoServiceGrpc.class) {
        if ((getGetBillingInfoMethod = BillingInfoServiceGrpc.getGetBillingInfoMethod) == null) {
          BillingInfoServiceGrpc.getGetBillingInfoMethod = getGetBillingInfoMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.billing.v1alpha1.GetBillingInfoRequest, cloud.cbws.api.billing.v1alpha1.BillingInfo>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetBillingInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.billing.v1alpha1.GetBillingInfoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.billing.v1alpha1.BillingInfo.getDefaultInstance()))
              .setSchemaDescriptor(new BillingInfoServiceMethodDescriptorSupplier("GetBillingInfo"))
              .build();
        }
      }
    }
    return getGetBillingInfoMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.billing.v1alpha1.UpdateBillingInfoRequest,
      com.google.longrunning.Operation> getUpdateBillingInfoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateBillingInfo",
      requestType = cloud.cbws.api.billing.v1alpha1.UpdateBillingInfoRequest.class,
      responseType = com.google.longrunning.Operation.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.billing.v1alpha1.UpdateBillingInfoRequest,
      com.google.longrunning.Operation> getUpdateBillingInfoMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.billing.v1alpha1.UpdateBillingInfoRequest, com.google.longrunning.Operation> getUpdateBillingInfoMethod;
    if ((getUpdateBillingInfoMethod = BillingInfoServiceGrpc.getUpdateBillingInfoMethod) == null) {
      synchronized (BillingInfoServiceGrpc.class) {
        if ((getUpdateBillingInfoMethod = BillingInfoServiceGrpc.getUpdateBillingInfoMethod) == null) {
          BillingInfoServiceGrpc.getUpdateBillingInfoMethod = getUpdateBillingInfoMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.billing.v1alpha1.UpdateBillingInfoRequest, com.google.longrunning.Operation>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateBillingInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.billing.v1alpha1.UpdateBillingInfoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.longrunning.Operation.getDefaultInstance()))
              .setSchemaDescriptor(new BillingInfoServiceMethodDescriptorSupplier("UpdateBillingInfo"))
              .build();
        }
      }
    }
    return getUpdateBillingInfoMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.billing.v1alpha1.DeleteBillingInfoRequest,
      com.google.longrunning.Operation> getDeleteBillingInfoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteBillingInfo",
      requestType = cloud.cbws.api.billing.v1alpha1.DeleteBillingInfoRequest.class,
      responseType = com.google.longrunning.Operation.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.billing.v1alpha1.DeleteBillingInfoRequest,
      com.google.longrunning.Operation> getDeleteBillingInfoMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.billing.v1alpha1.DeleteBillingInfoRequest, com.google.longrunning.Operation> getDeleteBillingInfoMethod;
    if ((getDeleteBillingInfoMethod = BillingInfoServiceGrpc.getDeleteBillingInfoMethod) == null) {
      synchronized (BillingInfoServiceGrpc.class) {
        if ((getDeleteBillingInfoMethod = BillingInfoServiceGrpc.getDeleteBillingInfoMethod) == null) {
          BillingInfoServiceGrpc.getDeleteBillingInfoMethod = getDeleteBillingInfoMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.billing.v1alpha1.DeleteBillingInfoRequest, com.google.longrunning.Operation>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteBillingInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.billing.v1alpha1.DeleteBillingInfoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.longrunning.Operation.getDefaultInstance()))
              .setSchemaDescriptor(new BillingInfoServiceMethodDescriptorSupplier("DeleteBillingInfo"))
              .build();
        }
      }
    }
    return getDeleteBillingInfoMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.billing.v1alpha1.ResolveBillingInfoRequest,
      cloud.cbws.api.billing.v1alpha1.ResolveBillingInfoResponse> getResolveBillingInfoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ResolveBillingInfo",
      requestType = cloud.cbws.api.billing.v1alpha1.ResolveBillingInfoRequest.class,
      responseType = cloud.cbws.api.billing.v1alpha1.ResolveBillingInfoResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.billing.v1alpha1.ResolveBillingInfoRequest,
      cloud.cbws.api.billing.v1alpha1.ResolveBillingInfoResponse> getResolveBillingInfoMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.billing.v1alpha1.ResolveBillingInfoRequest, cloud.cbws.api.billing.v1alpha1.ResolveBillingInfoResponse> getResolveBillingInfoMethod;
    if ((getResolveBillingInfoMethod = BillingInfoServiceGrpc.getResolveBillingInfoMethod) == null) {
      synchronized (BillingInfoServiceGrpc.class) {
        if ((getResolveBillingInfoMethod = BillingInfoServiceGrpc.getResolveBillingInfoMethod) == null) {
          BillingInfoServiceGrpc.getResolveBillingInfoMethod = getResolveBillingInfoMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.billing.v1alpha1.ResolveBillingInfoRequest, cloud.cbws.api.billing.v1alpha1.ResolveBillingInfoResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ResolveBillingInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.billing.v1alpha1.ResolveBillingInfoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.billing.v1alpha1.ResolveBillingInfoResponse.getDefaultInstance()))
              .setSchemaDescriptor(new BillingInfoServiceMethodDescriptorSupplier("ResolveBillingInfo"))
              .build();
        }
      }
    }
    return getResolveBillingInfoMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static BillingInfoServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<BillingInfoServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<BillingInfoServiceStub>() {
        @java.lang.Override
        public BillingInfoServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new BillingInfoServiceStub(channel, callOptions);
        }
      };
    return BillingInfoServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports all types of calls on the service
   */
  public static BillingInfoServiceBlockingV2Stub newBlockingV2Stub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<BillingInfoServiceBlockingV2Stub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<BillingInfoServiceBlockingV2Stub>() {
        @java.lang.Override
        public BillingInfoServiceBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new BillingInfoServiceBlockingV2Stub(channel, callOptions);
        }
      };
    return BillingInfoServiceBlockingV2Stub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static BillingInfoServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<BillingInfoServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<BillingInfoServiceBlockingStub>() {
        @java.lang.Override
        public BillingInfoServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new BillingInfoServiceBlockingStub(channel, callOptions);
        }
      };
    return BillingInfoServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static BillingInfoServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<BillingInfoServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<BillingInfoServiceFutureStub>() {
        @java.lang.Override
        public BillingInfoServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new BillingInfoServiceFutureStub(channel, callOptions);
        }
      };
    return BillingInfoServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * Manages which billing account an organization, folder, or project is explicitly billed
   * against, and resolves what a project is actually billed against once inheritance from its
   * folders and organization is taken into account. See
   * [BillingInfo][cbws.billing.v1alpha1.BillingInfo].
   * </pre>
   */
  public interface AsyncService {

    /**
     * <pre>
     * Gets the billing info explicitly set on an organization, folder, or project. Returns
     * NOT_FOUND for a folder or project with none set - call
     * [ResolveBillingInfo][cbws.billing.v1alpha1.BillingInfoService.ResolveBillingInfo] for what a
     * project is actually billed against once inheritance is taken into account.
     * </pre>
     */
    default void getBillingInfo(cloud.cbws.api.billing.v1alpha1.GetBillingInfoRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.billing.v1alpha1.BillingInfo> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetBillingInfoMethod(), responseObserver);
    }

    /**
     * <pre>
     * Sets the billing account an organization, folder, or project is explicitly billed against,
     * creating the billing info if none was set yet. An organization's billing info can be
     * replaced but never removed - see
     * [DeleteBillingInfo][cbws.billing.v1alpha1.BillingInfoService.DeleteBillingInfo].
     * </pre>
     */
    default void updateBillingInfo(cloud.cbws.api.billing.v1alpha1.UpdateBillingInfoRequest request,
        io.grpc.stub.StreamObserver<com.google.longrunning.Operation> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateBillingInfoMethod(), responseObserver);
    }

    /**
     * <pre>
     * Removes the billing info explicitly set on a folder or project, so it goes back to resolving
     * from its parent. Refused with FAILED_PRECONDITION for an organization, which must always
     * resolve to an explicit billing account.
     * </pre>
     */
    default void deleteBillingInfo(cloud.cbws.api.billing.v1alpha1.DeleteBillingInfoRequest request,
        io.grpc.stub.StreamObserver<com.google.longrunning.Operation> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteBillingInfoMethod(), responseObserver);
    }

    /**
     * <pre>
     * Resolves what a project is actually billed against: its own billing info if it has one,
     * otherwise the nearest explicit billing info on an ancestor folder, otherwise its
     * organization's.
     * </pre>
     */
    default void resolveBillingInfo(cloud.cbws.api.billing.v1alpha1.ResolveBillingInfoRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.billing.v1alpha1.ResolveBillingInfoResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getResolveBillingInfoMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service BillingInfoService.
   * <pre>
   * Manages which billing account an organization, folder, or project is explicitly billed
   * against, and resolves what a project is actually billed against once inheritance from its
   * folders and organization is taken into account. See
   * [BillingInfo][cbws.billing.v1alpha1.BillingInfo].
   * </pre>
   */
  public static abstract class BillingInfoServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return BillingInfoServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service BillingInfoService.
   * <pre>
   * Manages which billing account an organization, folder, or project is explicitly billed
   * against, and resolves what a project is actually billed against once inheritance from its
   * folders and organization is taken into account. See
   * [BillingInfo][cbws.billing.v1alpha1.BillingInfo].
   * </pre>
   */
  public static final class BillingInfoServiceStub
      extends io.grpc.stub.AbstractAsyncStub<BillingInfoServiceStub> {
    private BillingInfoServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected BillingInfoServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new BillingInfoServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * Gets the billing info explicitly set on an organization, folder, or project. Returns
     * NOT_FOUND for a folder or project with none set - call
     * [ResolveBillingInfo][cbws.billing.v1alpha1.BillingInfoService.ResolveBillingInfo] for what a
     * project is actually billed against once inheritance is taken into account.
     * </pre>
     */
    public void getBillingInfo(cloud.cbws.api.billing.v1alpha1.GetBillingInfoRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.billing.v1alpha1.BillingInfo> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetBillingInfoMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Sets the billing account an organization, folder, or project is explicitly billed against,
     * creating the billing info if none was set yet. An organization's billing info can be
     * replaced but never removed - see
     * [DeleteBillingInfo][cbws.billing.v1alpha1.BillingInfoService.DeleteBillingInfo].
     * </pre>
     */
    public void updateBillingInfo(cloud.cbws.api.billing.v1alpha1.UpdateBillingInfoRequest request,
        io.grpc.stub.StreamObserver<com.google.longrunning.Operation> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateBillingInfoMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Removes the billing info explicitly set on a folder or project, so it goes back to resolving
     * from its parent. Refused with FAILED_PRECONDITION for an organization, which must always
     * resolve to an explicit billing account.
     * </pre>
     */
    public void deleteBillingInfo(cloud.cbws.api.billing.v1alpha1.DeleteBillingInfoRequest request,
        io.grpc.stub.StreamObserver<com.google.longrunning.Operation> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteBillingInfoMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Resolves what a project is actually billed against: its own billing info if it has one,
     * otherwise the nearest explicit billing info on an ancestor folder, otherwise its
     * organization's.
     * </pre>
     */
    public void resolveBillingInfo(cloud.cbws.api.billing.v1alpha1.ResolveBillingInfoRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.billing.v1alpha1.ResolveBillingInfoResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getResolveBillingInfoMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service BillingInfoService.
   * <pre>
   * Manages which billing account an organization, folder, or project is explicitly billed
   * against, and resolves what a project is actually billed against once inheritance from its
   * folders and organization is taken into account. See
   * [BillingInfo][cbws.billing.v1alpha1.BillingInfo].
   * </pre>
   */
  public static final class BillingInfoServiceBlockingV2Stub
      extends io.grpc.stub.AbstractBlockingStub<BillingInfoServiceBlockingV2Stub> {
    private BillingInfoServiceBlockingV2Stub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected BillingInfoServiceBlockingV2Stub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new BillingInfoServiceBlockingV2Stub(channel, callOptions);
    }

    /**
     * <pre>
     * Gets the billing info explicitly set on an organization, folder, or project. Returns
     * NOT_FOUND for a folder or project with none set - call
     * [ResolveBillingInfo][cbws.billing.v1alpha1.BillingInfoService.ResolveBillingInfo] for what a
     * project is actually billed against once inheritance is taken into account.
     * </pre>
     */
    public cloud.cbws.api.billing.v1alpha1.BillingInfo getBillingInfo(cloud.cbws.api.billing.v1alpha1.GetBillingInfoRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getGetBillingInfoMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Sets the billing account an organization, folder, or project is explicitly billed against,
     * creating the billing info if none was set yet. An organization's billing info can be
     * replaced but never removed - see
     * [DeleteBillingInfo][cbws.billing.v1alpha1.BillingInfoService.DeleteBillingInfo].
     * </pre>
     */
    public com.google.longrunning.Operation updateBillingInfo(cloud.cbws.api.billing.v1alpha1.UpdateBillingInfoRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getUpdateBillingInfoMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Removes the billing info explicitly set on a folder or project, so it goes back to resolving
     * from its parent. Refused with FAILED_PRECONDITION for an organization, which must always
     * resolve to an explicit billing account.
     * </pre>
     */
    public com.google.longrunning.Operation deleteBillingInfo(cloud.cbws.api.billing.v1alpha1.DeleteBillingInfoRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getDeleteBillingInfoMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Resolves what a project is actually billed against: its own billing info if it has one,
     * otherwise the nearest explicit billing info on an ancestor folder, otherwise its
     * organization's.
     * </pre>
     */
    public cloud.cbws.api.billing.v1alpha1.ResolveBillingInfoResponse resolveBillingInfo(cloud.cbws.api.billing.v1alpha1.ResolveBillingInfoRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getResolveBillingInfoMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do limited synchronous rpc calls to service BillingInfoService.
   * <pre>
   * Manages which billing account an organization, folder, or project is explicitly billed
   * against, and resolves what a project is actually billed against once inheritance from its
   * folders and organization is taken into account. See
   * [BillingInfo][cbws.billing.v1alpha1.BillingInfo].
   * </pre>
   */
  public static final class BillingInfoServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<BillingInfoServiceBlockingStub> {
    private BillingInfoServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected BillingInfoServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new BillingInfoServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * Gets the billing info explicitly set on an organization, folder, or project. Returns
     * NOT_FOUND for a folder or project with none set - call
     * [ResolveBillingInfo][cbws.billing.v1alpha1.BillingInfoService.ResolveBillingInfo] for what a
     * project is actually billed against once inheritance is taken into account.
     * </pre>
     */
    public cloud.cbws.api.billing.v1alpha1.BillingInfo getBillingInfo(cloud.cbws.api.billing.v1alpha1.GetBillingInfoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetBillingInfoMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Sets the billing account an organization, folder, or project is explicitly billed against,
     * creating the billing info if none was set yet. An organization's billing info can be
     * replaced but never removed - see
     * [DeleteBillingInfo][cbws.billing.v1alpha1.BillingInfoService.DeleteBillingInfo].
     * </pre>
     */
    public com.google.longrunning.Operation updateBillingInfo(cloud.cbws.api.billing.v1alpha1.UpdateBillingInfoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateBillingInfoMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Removes the billing info explicitly set on a folder or project, so it goes back to resolving
     * from its parent. Refused with FAILED_PRECONDITION for an organization, which must always
     * resolve to an explicit billing account.
     * </pre>
     */
    public com.google.longrunning.Operation deleteBillingInfo(cloud.cbws.api.billing.v1alpha1.DeleteBillingInfoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteBillingInfoMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Resolves what a project is actually billed against: its own billing info if it has one,
     * otherwise the nearest explicit billing info on an ancestor folder, otherwise its
     * organization's.
     * </pre>
     */
    public cloud.cbws.api.billing.v1alpha1.ResolveBillingInfoResponse resolveBillingInfo(cloud.cbws.api.billing.v1alpha1.ResolveBillingInfoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getResolveBillingInfoMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service BillingInfoService.
   * <pre>
   * Manages which billing account an organization, folder, or project is explicitly billed
   * against, and resolves what a project is actually billed against once inheritance from its
   * folders and organization is taken into account. See
   * [BillingInfo][cbws.billing.v1alpha1.BillingInfo].
   * </pre>
   */
  public static final class BillingInfoServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<BillingInfoServiceFutureStub> {
    private BillingInfoServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected BillingInfoServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new BillingInfoServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * Gets the billing info explicitly set on an organization, folder, or project. Returns
     * NOT_FOUND for a folder or project with none set - call
     * [ResolveBillingInfo][cbws.billing.v1alpha1.BillingInfoService.ResolveBillingInfo] for what a
     * project is actually billed against once inheritance is taken into account.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<cloud.cbws.api.billing.v1alpha1.BillingInfo> getBillingInfo(
        cloud.cbws.api.billing.v1alpha1.GetBillingInfoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetBillingInfoMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Sets the billing account an organization, folder, or project is explicitly billed against,
     * creating the billing info if none was set yet. An organization's billing info can be
     * replaced but never removed - see
     * [DeleteBillingInfo][cbws.billing.v1alpha1.BillingInfoService.DeleteBillingInfo].
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.longrunning.Operation> updateBillingInfo(
        cloud.cbws.api.billing.v1alpha1.UpdateBillingInfoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateBillingInfoMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Removes the billing info explicitly set on a folder or project, so it goes back to resolving
     * from its parent. Refused with FAILED_PRECONDITION for an organization, which must always
     * resolve to an explicit billing account.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.longrunning.Operation> deleteBillingInfo(
        cloud.cbws.api.billing.v1alpha1.DeleteBillingInfoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteBillingInfoMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Resolves what a project is actually billed against: its own billing info if it has one,
     * otherwise the nearest explicit billing info on an ancestor folder, otherwise its
     * organization's.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<cloud.cbws.api.billing.v1alpha1.ResolveBillingInfoResponse> resolveBillingInfo(
        cloud.cbws.api.billing.v1alpha1.ResolveBillingInfoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getResolveBillingInfoMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_BILLING_INFO = 0;
  private static final int METHODID_UPDATE_BILLING_INFO = 1;
  private static final int METHODID_DELETE_BILLING_INFO = 2;
  private static final int METHODID_RESOLVE_BILLING_INFO = 3;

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
        case METHODID_GET_BILLING_INFO:
          serviceImpl.getBillingInfo((cloud.cbws.api.billing.v1alpha1.GetBillingInfoRequest) request,
              (io.grpc.stub.StreamObserver<cloud.cbws.api.billing.v1alpha1.BillingInfo>) responseObserver);
          break;
        case METHODID_UPDATE_BILLING_INFO:
          serviceImpl.updateBillingInfo((cloud.cbws.api.billing.v1alpha1.UpdateBillingInfoRequest) request,
              (io.grpc.stub.StreamObserver<com.google.longrunning.Operation>) responseObserver);
          break;
        case METHODID_DELETE_BILLING_INFO:
          serviceImpl.deleteBillingInfo((cloud.cbws.api.billing.v1alpha1.DeleteBillingInfoRequest) request,
              (io.grpc.stub.StreamObserver<com.google.longrunning.Operation>) responseObserver);
          break;
        case METHODID_RESOLVE_BILLING_INFO:
          serviceImpl.resolveBillingInfo((cloud.cbws.api.billing.v1alpha1.ResolveBillingInfoRequest) request,
              (io.grpc.stub.StreamObserver<cloud.cbws.api.billing.v1alpha1.ResolveBillingInfoResponse>) responseObserver);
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
          getGetBillingInfoMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.billing.v1alpha1.GetBillingInfoRequest,
              cloud.cbws.api.billing.v1alpha1.BillingInfo>(
                service, METHODID_GET_BILLING_INFO)))
        .addMethod(
          getUpdateBillingInfoMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.billing.v1alpha1.UpdateBillingInfoRequest,
              com.google.longrunning.Operation>(
                service, METHODID_UPDATE_BILLING_INFO)))
        .addMethod(
          getDeleteBillingInfoMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.billing.v1alpha1.DeleteBillingInfoRequest,
              com.google.longrunning.Operation>(
                service, METHODID_DELETE_BILLING_INFO)))
        .addMethod(
          getResolveBillingInfoMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.billing.v1alpha1.ResolveBillingInfoRequest,
              cloud.cbws.api.billing.v1alpha1.ResolveBillingInfoResponse>(
                service, METHODID_RESOLVE_BILLING_INFO)))
        .build();
  }

  private static abstract class BillingInfoServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    BillingInfoServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return cloud.cbws.api.billing.v1alpha1.BillingInfoServiceProto.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("BillingInfoService");
    }
  }

  private static final class BillingInfoServiceFileDescriptorSupplier
      extends BillingInfoServiceBaseDescriptorSupplier {
    BillingInfoServiceFileDescriptorSupplier() {}
  }

  private static final class BillingInfoServiceMethodDescriptorSupplier
      extends BillingInfoServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    BillingInfoServiceMethodDescriptorSupplier(java.lang.String methodName) {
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
      synchronized (BillingInfoServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new BillingInfoServiceFileDescriptorSupplier())
              .addMethod(getGetBillingInfoMethod())
              .addMethod(getUpdateBillingInfoMethod())
              .addMethod(getDeleteBillingInfoMethod())
              .addMethod(getResolveBillingInfoMethod())
              .build();
        }
      }
    }
    return result;
  }
}
