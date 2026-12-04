package cloud.cbws.api.billing.v1alpha1;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * Manages billing accounts: the commercial unit usage is rated against. See
 * [BillingAccount][cbws.billing.v1alpha1.BillingAccount].
 * </pre>
 */
@io.grpc.stub.annotations.GrpcGenerated
public final class BillingAccountsServiceGrpc {

  private BillingAccountsServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "cbws.billing.v1alpha1.BillingAccountsService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.billing.v1alpha1.ListBillingAccountsRequest,
      cloud.cbws.api.billing.v1alpha1.ListBillingAccountsResponse> getListBillingAccountsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListBillingAccounts",
      requestType = cloud.cbws.api.billing.v1alpha1.ListBillingAccountsRequest.class,
      responseType = cloud.cbws.api.billing.v1alpha1.ListBillingAccountsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.billing.v1alpha1.ListBillingAccountsRequest,
      cloud.cbws.api.billing.v1alpha1.ListBillingAccountsResponse> getListBillingAccountsMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.billing.v1alpha1.ListBillingAccountsRequest, cloud.cbws.api.billing.v1alpha1.ListBillingAccountsResponse> getListBillingAccountsMethod;
    if ((getListBillingAccountsMethod = BillingAccountsServiceGrpc.getListBillingAccountsMethod) == null) {
      synchronized (BillingAccountsServiceGrpc.class) {
        if ((getListBillingAccountsMethod = BillingAccountsServiceGrpc.getListBillingAccountsMethod) == null) {
          BillingAccountsServiceGrpc.getListBillingAccountsMethod = getListBillingAccountsMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.billing.v1alpha1.ListBillingAccountsRequest, cloud.cbws.api.billing.v1alpha1.ListBillingAccountsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListBillingAccounts"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.billing.v1alpha1.ListBillingAccountsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.billing.v1alpha1.ListBillingAccountsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new BillingAccountsServiceMethodDescriptorSupplier("ListBillingAccounts"))
              .build();
        }
      }
    }
    return getListBillingAccountsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.billing.v1alpha1.GetBillingAccountRequest,
      cloud.cbws.api.billing.v1alpha1.BillingAccount> getGetBillingAccountMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetBillingAccount",
      requestType = cloud.cbws.api.billing.v1alpha1.GetBillingAccountRequest.class,
      responseType = cloud.cbws.api.billing.v1alpha1.BillingAccount.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.billing.v1alpha1.GetBillingAccountRequest,
      cloud.cbws.api.billing.v1alpha1.BillingAccount> getGetBillingAccountMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.billing.v1alpha1.GetBillingAccountRequest, cloud.cbws.api.billing.v1alpha1.BillingAccount> getGetBillingAccountMethod;
    if ((getGetBillingAccountMethod = BillingAccountsServiceGrpc.getGetBillingAccountMethod) == null) {
      synchronized (BillingAccountsServiceGrpc.class) {
        if ((getGetBillingAccountMethod = BillingAccountsServiceGrpc.getGetBillingAccountMethod) == null) {
          BillingAccountsServiceGrpc.getGetBillingAccountMethod = getGetBillingAccountMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.billing.v1alpha1.GetBillingAccountRequest, cloud.cbws.api.billing.v1alpha1.BillingAccount>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetBillingAccount"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.billing.v1alpha1.GetBillingAccountRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.billing.v1alpha1.BillingAccount.getDefaultInstance()))
              .setSchemaDescriptor(new BillingAccountsServiceMethodDescriptorSupplier("GetBillingAccount"))
              .build();
        }
      }
    }
    return getGetBillingAccountMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.billing.v1alpha1.CreateBillingAccountRequest,
      com.google.longrunning.Operation> getCreateBillingAccountMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateBillingAccount",
      requestType = cloud.cbws.api.billing.v1alpha1.CreateBillingAccountRequest.class,
      responseType = com.google.longrunning.Operation.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.billing.v1alpha1.CreateBillingAccountRequest,
      com.google.longrunning.Operation> getCreateBillingAccountMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.billing.v1alpha1.CreateBillingAccountRequest, com.google.longrunning.Operation> getCreateBillingAccountMethod;
    if ((getCreateBillingAccountMethod = BillingAccountsServiceGrpc.getCreateBillingAccountMethod) == null) {
      synchronized (BillingAccountsServiceGrpc.class) {
        if ((getCreateBillingAccountMethod = BillingAccountsServiceGrpc.getCreateBillingAccountMethod) == null) {
          BillingAccountsServiceGrpc.getCreateBillingAccountMethod = getCreateBillingAccountMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.billing.v1alpha1.CreateBillingAccountRequest, com.google.longrunning.Operation>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateBillingAccount"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.billing.v1alpha1.CreateBillingAccountRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.longrunning.Operation.getDefaultInstance()))
              .setSchemaDescriptor(new BillingAccountsServiceMethodDescriptorSupplier("CreateBillingAccount"))
              .build();
        }
      }
    }
    return getCreateBillingAccountMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.billing.v1alpha1.UpdateBillingAccountRequest,
      com.google.longrunning.Operation> getUpdateBillingAccountMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateBillingAccount",
      requestType = cloud.cbws.api.billing.v1alpha1.UpdateBillingAccountRequest.class,
      responseType = com.google.longrunning.Operation.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.billing.v1alpha1.UpdateBillingAccountRequest,
      com.google.longrunning.Operation> getUpdateBillingAccountMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.billing.v1alpha1.UpdateBillingAccountRequest, com.google.longrunning.Operation> getUpdateBillingAccountMethod;
    if ((getUpdateBillingAccountMethod = BillingAccountsServiceGrpc.getUpdateBillingAccountMethod) == null) {
      synchronized (BillingAccountsServiceGrpc.class) {
        if ((getUpdateBillingAccountMethod = BillingAccountsServiceGrpc.getUpdateBillingAccountMethod) == null) {
          BillingAccountsServiceGrpc.getUpdateBillingAccountMethod = getUpdateBillingAccountMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.billing.v1alpha1.UpdateBillingAccountRequest, com.google.longrunning.Operation>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateBillingAccount"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.billing.v1alpha1.UpdateBillingAccountRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.longrunning.Operation.getDefaultInstance()))
              .setSchemaDescriptor(new BillingAccountsServiceMethodDescriptorSupplier("UpdateBillingAccount"))
              .build();
        }
      }
    }
    return getUpdateBillingAccountMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.billing.v1alpha1.DeleteBillingAccountRequest,
      com.google.longrunning.Operation> getDeleteBillingAccountMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteBillingAccount",
      requestType = cloud.cbws.api.billing.v1alpha1.DeleteBillingAccountRequest.class,
      responseType = com.google.longrunning.Operation.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.billing.v1alpha1.DeleteBillingAccountRequest,
      com.google.longrunning.Operation> getDeleteBillingAccountMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.billing.v1alpha1.DeleteBillingAccountRequest, com.google.longrunning.Operation> getDeleteBillingAccountMethod;
    if ((getDeleteBillingAccountMethod = BillingAccountsServiceGrpc.getDeleteBillingAccountMethod) == null) {
      synchronized (BillingAccountsServiceGrpc.class) {
        if ((getDeleteBillingAccountMethod = BillingAccountsServiceGrpc.getDeleteBillingAccountMethod) == null) {
          BillingAccountsServiceGrpc.getDeleteBillingAccountMethod = getDeleteBillingAccountMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.billing.v1alpha1.DeleteBillingAccountRequest, com.google.longrunning.Operation>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteBillingAccount"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.billing.v1alpha1.DeleteBillingAccountRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.longrunning.Operation.getDefaultInstance()))
              .setSchemaDescriptor(new BillingAccountsServiceMethodDescriptorSupplier("DeleteBillingAccount"))
              .build();
        }
      }
    }
    return getDeleteBillingAccountMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static BillingAccountsServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<BillingAccountsServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<BillingAccountsServiceStub>() {
        @java.lang.Override
        public BillingAccountsServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new BillingAccountsServiceStub(channel, callOptions);
        }
      };
    return BillingAccountsServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports all types of calls on the service
   */
  public static BillingAccountsServiceBlockingV2Stub newBlockingV2Stub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<BillingAccountsServiceBlockingV2Stub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<BillingAccountsServiceBlockingV2Stub>() {
        @java.lang.Override
        public BillingAccountsServiceBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new BillingAccountsServiceBlockingV2Stub(channel, callOptions);
        }
      };
    return BillingAccountsServiceBlockingV2Stub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static BillingAccountsServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<BillingAccountsServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<BillingAccountsServiceBlockingStub>() {
        @java.lang.Override
        public BillingAccountsServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new BillingAccountsServiceBlockingStub(channel, callOptions);
        }
      };
    return BillingAccountsServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static BillingAccountsServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<BillingAccountsServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<BillingAccountsServiceFutureStub>() {
        @java.lang.Override
        public BillingAccountsServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new BillingAccountsServiceFutureStub(channel, callOptions);
        }
      };
    return BillingAccountsServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * Manages billing accounts: the commercial unit usage is rated against. See
   * [BillingAccount][cbws.billing.v1alpha1.BillingAccount].
   * </pre>
   */
  public interface AsyncService {

    /**
     * <pre>
     * Lists the billing accounts of an organization.
     * </pre>
     */
    default void listBillingAccounts(cloud.cbws.api.billing.v1alpha1.ListBillingAccountsRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.billing.v1alpha1.ListBillingAccountsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListBillingAccountsMethod(), responseObserver);
    }

    /**
     * <pre>
     * Gets a billing account.
     * </pre>
     */
    default void getBillingAccount(cloud.cbws.api.billing.v1alpha1.GetBillingAccountRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.billing.v1alpha1.BillingAccount> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetBillingAccountMethod(), responseObserver);
    }

    /**
     * <pre>
     * Creates a billing account.
     * </pre>
     */
    default void createBillingAccount(cloud.cbws.api.billing.v1alpha1.CreateBillingAccountRequest request,
        io.grpc.stub.StreamObserver<com.google.longrunning.Operation> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateBillingAccountMethod(), responseObserver);
    }

    /**
     * <pre>
     * Changes the display name of a billing account. The display name is the only field that can
     * be changed.
     * </pre>
     */
    default void updateBillingAccount(cloud.cbws.api.billing.v1alpha1.UpdateBillingAccountRequest request,
        io.grpc.stub.StreamObserver<com.google.longrunning.Operation> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateBillingAccountMethod(), responseObserver);
    }

    /**
     * <pre>
     * Deletes a billing account.
     * </pre>
     */
    default void deleteBillingAccount(cloud.cbws.api.billing.v1alpha1.DeleteBillingAccountRequest request,
        io.grpc.stub.StreamObserver<com.google.longrunning.Operation> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteBillingAccountMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service BillingAccountsService.
   * <pre>
   * Manages billing accounts: the commercial unit usage is rated against. See
   * [BillingAccount][cbws.billing.v1alpha1.BillingAccount].
   * </pre>
   */
  public static abstract class BillingAccountsServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return BillingAccountsServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service BillingAccountsService.
   * <pre>
   * Manages billing accounts: the commercial unit usage is rated against. See
   * [BillingAccount][cbws.billing.v1alpha1.BillingAccount].
   * </pre>
   */
  public static final class BillingAccountsServiceStub
      extends io.grpc.stub.AbstractAsyncStub<BillingAccountsServiceStub> {
    private BillingAccountsServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected BillingAccountsServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new BillingAccountsServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * Lists the billing accounts of an organization.
     * </pre>
     */
    public void listBillingAccounts(cloud.cbws.api.billing.v1alpha1.ListBillingAccountsRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.billing.v1alpha1.ListBillingAccountsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListBillingAccountsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Gets a billing account.
     * </pre>
     */
    public void getBillingAccount(cloud.cbws.api.billing.v1alpha1.GetBillingAccountRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.billing.v1alpha1.BillingAccount> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetBillingAccountMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Creates a billing account.
     * </pre>
     */
    public void createBillingAccount(cloud.cbws.api.billing.v1alpha1.CreateBillingAccountRequest request,
        io.grpc.stub.StreamObserver<com.google.longrunning.Operation> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateBillingAccountMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Changes the display name of a billing account. The display name is the only field that can
     * be changed.
     * </pre>
     */
    public void updateBillingAccount(cloud.cbws.api.billing.v1alpha1.UpdateBillingAccountRequest request,
        io.grpc.stub.StreamObserver<com.google.longrunning.Operation> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateBillingAccountMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Deletes a billing account.
     * </pre>
     */
    public void deleteBillingAccount(cloud.cbws.api.billing.v1alpha1.DeleteBillingAccountRequest request,
        io.grpc.stub.StreamObserver<com.google.longrunning.Operation> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteBillingAccountMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service BillingAccountsService.
   * <pre>
   * Manages billing accounts: the commercial unit usage is rated against. See
   * [BillingAccount][cbws.billing.v1alpha1.BillingAccount].
   * </pre>
   */
  public static final class BillingAccountsServiceBlockingV2Stub
      extends io.grpc.stub.AbstractBlockingStub<BillingAccountsServiceBlockingV2Stub> {
    private BillingAccountsServiceBlockingV2Stub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected BillingAccountsServiceBlockingV2Stub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new BillingAccountsServiceBlockingV2Stub(channel, callOptions);
    }

    /**
     * <pre>
     * Lists the billing accounts of an organization.
     * </pre>
     */
    public cloud.cbws.api.billing.v1alpha1.ListBillingAccountsResponse listBillingAccounts(cloud.cbws.api.billing.v1alpha1.ListBillingAccountsRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getListBillingAccountsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Gets a billing account.
     * </pre>
     */
    public cloud.cbws.api.billing.v1alpha1.BillingAccount getBillingAccount(cloud.cbws.api.billing.v1alpha1.GetBillingAccountRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getGetBillingAccountMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Creates a billing account.
     * </pre>
     */
    public com.google.longrunning.Operation createBillingAccount(cloud.cbws.api.billing.v1alpha1.CreateBillingAccountRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getCreateBillingAccountMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Changes the display name of a billing account. The display name is the only field that can
     * be changed.
     * </pre>
     */
    public com.google.longrunning.Operation updateBillingAccount(cloud.cbws.api.billing.v1alpha1.UpdateBillingAccountRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getUpdateBillingAccountMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Deletes a billing account.
     * </pre>
     */
    public com.google.longrunning.Operation deleteBillingAccount(cloud.cbws.api.billing.v1alpha1.DeleteBillingAccountRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getDeleteBillingAccountMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do limited synchronous rpc calls to service BillingAccountsService.
   * <pre>
   * Manages billing accounts: the commercial unit usage is rated against. See
   * [BillingAccount][cbws.billing.v1alpha1.BillingAccount].
   * </pre>
   */
  public static final class BillingAccountsServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<BillingAccountsServiceBlockingStub> {
    private BillingAccountsServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected BillingAccountsServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new BillingAccountsServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * Lists the billing accounts of an organization.
     * </pre>
     */
    public cloud.cbws.api.billing.v1alpha1.ListBillingAccountsResponse listBillingAccounts(cloud.cbws.api.billing.v1alpha1.ListBillingAccountsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListBillingAccountsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Gets a billing account.
     * </pre>
     */
    public cloud.cbws.api.billing.v1alpha1.BillingAccount getBillingAccount(cloud.cbws.api.billing.v1alpha1.GetBillingAccountRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetBillingAccountMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Creates a billing account.
     * </pre>
     */
    public com.google.longrunning.Operation createBillingAccount(cloud.cbws.api.billing.v1alpha1.CreateBillingAccountRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateBillingAccountMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Changes the display name of a billing account. The display name is the only field that can
     * be changed.
     * </pre>
     */
    public com.google.longrunning.Operation updateBillingAccount(cloud.cbws.api.billing.v1alpha1.UpdateBillingAccountRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateBillingAccountMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Deletes a billing account.
     * </pre>
     */
    public com.google.longrunning.Operation deleteBillingAccount(cloud.cbws.api.billing.v1alpha1.DeleteBillingAccountRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteBillingAccountMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service BillingAccountsService.
   * <pre>
   * Manages billing accounts: the commercial unit usage is rated against. See
   * [BillingAccount][cbws.billing.v1alpha1.BillingAccount].
   * </pre>
   */
  public static final class BillingAccountsServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<BillingAccountsServiceFutureStub> {
    private BillingAccountsServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected BillingAccountsServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new BillingAccountsServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * Lists the billing accounts of an organization.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<cloud.cbws.api.billing.v1alpha1.ListBillingAccountsResponse> listBillingAccounts(
        cloud.cbws.api.billing.v1alpha1.ListBillingAccountsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListBillingAccountsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Gets a billing account.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<cloud.cbws.api.billing.v1alpha1.BillingAccount> getBillingAccount(
        cloud.cbws.api.billing.v1alpha1.GetBillingAccountRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetBillingAccountMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Creates a billing account.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.longrunning.Operation> createBillingAccount(
        cloud.cbws.api.billing.v1alpha1.CreateBillingAccountRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateBillingAccountMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Changes the display name of a billing account. The display name is the only field that can
     * be changed.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.longrunning.Operation> updateBillingAccount(
        cloud.cbws.api.billing.v1alpha1.UpdateBillingAccountRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateBillingAccountMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Deletes a billing account.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.longrunning.Operation> deleteBillingAccount(
        cloud.cbws.api.billing.v1alpha1.DeleteBillingAccountRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteBillingAccountMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST_BILLING_ACCOUNTS = 0;
  private static final int METHODID_GET_BILLING_ACCOUNT = 1;
  private static final int METHODID_CREATE_BILLING_ACCOUNT = 2;
  private static final int METHODID_UPDATE_BILLING_ACCOUNT = 3;
  private static final int METHODID_DELETE_BILLING_ACCOUNT = 4;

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
        case METHODID_LIST_BILLING_ACCOUNTS:
          serviceImpl.listBillingAccounts((cloud.cbws.api.billing.v1alpha1.ListBillingAccountsRequest) request,
              (io.grpc.stub.StreamObserver<cloud.cbws.api.billing.v1alpha1.ListBillingAccountsResponse>) responseObserver);
          break;
        case METHODID_GET_BILLING_ACCOUNT:
          serviceImpl.getBillingAccount((cloud.cbws.api.billing.v1alpha1.GetBillingAccountRequest) request,
              (io.grpc.stub.StreamObserver<cloud.cbws.api.billing.v1alpha1.BillingAccount>) responseObserver);
          break;
        case METHODID_CREATE_BILLING_ACCOUNT:
          serviceImpl.createBillingAccount((cloud.cbws.api.billing.v1alpha1.CreateBillingAccountRequest) request,
              (io.grpc.stub.StreamObserver<com.google.longrunning.Operation>) responseObserver);
          break;
        case METHODID_UPDATE_BILLING_ACCOUNT:
          serviceImpl.updateBillingAccount((cloud.cbws.api.billing.v1alpha1.UpdateBillingAccountRequest) request,
              (io.grpc.stub.StreamObserver<com.google.longrunning.Operation>) responseObserver);
          break;
        case METHODID_DELETE_BILLING_ACCOUNT:
          serviceImpl.deleteBillingAccount((cloud.cbws.api.billing.v1alpha1.DeleteBillingAccountRequest) request,
              (io.grpc.stub.StreamObserver<com.google.longrunning.Operation>) responseObserver);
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
          getListBillingAccountsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.billing.v1alpha1.ListBillingAccountsRequest,
              cloud.cbws.api.billing.v1alpha1.ListBillingAccountsResponse>(
                service, METHODID_LIST_BILLING_ACCOUNTS)))
        .addMethod(
          getGetBillingAccountMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.billing.v1alpha1.GetBillingAccountRequest,
              cloud.cbws.api.billing.v1alpha1.BillingAccount>(
                service, METHODID_GET_BILLING_ACCOUNT)))
        .addMethod(
          getCreateBillingAccountMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.billing.v1alpha1.CreateBillingAccountRequest,
              com.google.longrunning.Operation>(
                service, METHODID_CREATE_BILLING_ACCOUNT)))
        .addMethod(
          getUpdateBillingAccountMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.billing.v1alpha1.UpdateBillingAccountRequest,
              com.google.longrunning.Operation>(
                service, METHODID_UPDATE_BILLING_ACCOUNT)))
        .addMethod(
          getDeleteBillingAccountMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.billing.v1alpha1.DeleteBillingAccountRequest,
              com.google.longrunning.Operation>(
                service, METHODID_DELETE_BILLING_ACCOUNT)))
        .build();
  }

  private static abstract class BillingAccountsServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    BillingAccountsServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return cloud.cbws.api.billing.v1alpha1.BillingAccountsProto.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("BillingAccountsService");
    }
  }

  private static final class BillingAccountsServiceFileDescriptorSupplier
      extends BillingAccountsServiceBaseDescriptorSupplier {
    BillingAccountsServiceFileDescriptorSupplier() {}
  }

  private static final class BillingAccountsServiceMethodDescriptorSupplier
      extends BillingAccountsServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    BillingAccountsServiceMethodDescriptorSupplier(java.lang.String methodName) {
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
      synchronized (BillingAccountsServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new BillingAccountsServiceFileDescriptorSupplier())
              .addMethod(getListBillingAccountsMethod())
              .addMethod(getGetBillingAccountMethod())
              .addMethod(getCreateBillingAccountMethod())
              .addMethod(getUpdateBillingAccountMethod())
              .addMethod(getDeleteBillingAccountMethod())
              .build();
        }
      }
    }
    return result;
  }
}
