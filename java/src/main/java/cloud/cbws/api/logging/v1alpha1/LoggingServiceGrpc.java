package cloud.cbws.api.logging.v1alpha1;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * Writes and reads the log entries of a project.
 * The same host also accepts log entries over the OpenTelemetry logs
 * protocol (OTLP) on gRPC, as an alternative to
 * [WriteLogEntries][cbws.logging.v1alpha1.LoggingService.WriteLogEntries].
 * </pre>
 */
@io.grpc.stub.annotations.GrpcGenerated
public final class LoggingServiceGrpc {

  private LoggingServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "cbws.logging.v1alpha1.LoggingService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.logging.v1alpha1.ListLogsRequest,
      cloud.cbws.api.logging.v1alpha1.ListLogsResponse> getListLogsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListLogs",
      requestType = cloud.cbws.api.logging.v1alpha1.ListLogsRequest.class,
      responseType = cloud.cbws.api.logging.v1alpha1.ListLogsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.logging.v1alpha1.ListLogsRequest,
      cloud.cbws.api.logging.v1alpha1.ListLogsResponse> getListLogsMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.logging.v1alpha1.ListLogsRequest, cloud.cbws.api.logging.v1alpha1.ListLogsResponse> getListLogsMethod;
    if ((getListLogsMethod = LoggingServiceGrpc.getListLogsMethod) == null) {
      synchronized (LoggingServiceGrpc.class) {
        if ((getListLogsMethod = LoggingServiceGrpc.getListLogsMethod) == null) {
          LoggingServiceGrpc.getListLogsMethod = getListLogsMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.logging.v1alpha1.ListLogsRequest, cloud.cbws.api.logging.v1alpha1.ListLogsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListLogs"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.logging.v1alpha1.ListLogsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.logging.v1alpha1.ListLogsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new LoggingServiceMethodDescriptorSupplier("ListLogs"))
              .build();
        }
      }
    }
    return getListLogsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.logging.v1alpha1.WriteLogEntriesRequest,
      cloud.cbws.api.logging.v1alpha1.WriteLogEntriesResponse> getWriteLogEntriesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "WriteLogEntries",
      requestType = cloud.cbws.api.logging.v1alpha1.WriteLogEntriesRequest.class,
      responseType = cloud.cbws.api.logging.v1alpha1.WriteLogEntriesResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.logging.v1alpha1.WriteLogEntriesRequest,
      cloud.cbws.api.logging.v1alpha1.WriteLogEntriesResponse> getWriteLogEntriesMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.logging.v1alpha1.WriteLogEntriesRequest, cloud.cbws.api.logging.v1alpha1.WriteLogEntriesResponse> getWriteLogEntriesMethod;
    if ((getWriteLogEntriesMethod = LoggingServiceGrpc.getWriteLogEntriesMethod) == null) {
      synchronized (LoggingServiceGrpc.class) {
        if ((getWriteLogEntriesMethod = LoggingServiceGrpc.getWriteLogEntriesMethod) == null) {
          LoggingServiceGrpc.getWriteLogEntriesMethod = getWriteLogEntriesMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.logging.v1alpha1.WriteLogEntriesRequest, cloud.cbws.api.logging.v1alpha1.WriteLogEntriesResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "WriteLogEntries"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.logging.v1alpha1.WriteLogEntriesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.logging.v1alpha1.WriteLogEntriesResponse.getDefaultInstance()))
              .setSchemaDescriptor(new LoggingServiceMethodDescriptorSupplier("WriteLogEntries"))
              .build();
        }
      }
    }
    return getWriteLogEntriesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.logging.v1alpha1.ListLogEntriesRequest,
      cloud.cbws.api.logging.v1alpha1.ListLogEntriesResponse> getListLogEntriesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListLogEntries",
      requestType = cloud.cbws.api.logging.v1alpha1.ListLogEntriesRequest.class,
      responseType = cloud.cbws.api.logging.v1alpha1.ListLogEntriesResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.logging.v1alpha1.ListLogEntriesRequest,
      cloud.cbws.api.logging.v1alpha1.ListLogEntriesResponse> getListLogEntriesMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.logging.v1alpha1.ListLogEntriesRequest, cloud.cbws.api.logging.v1alpha1.ListLogEntriesResponse> getListLogEntriesMethod;
    if ((getListLogEntriesMethod = LoggingServiceGrpc.getListLogEntriesMethod) == null) {
      synchronized (LoggingServiceGrpc.class) {
        if ((getListLogEntriesMethod = LoggingServiceGrpc.getListLogEntriesMethod) == null) {
          LoggingServiceGrpc.getListLogEntriesMethod = getListLogEntriesMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.logging.v1alpha1.ListLogEntriesRequest, cloud.cbws.api.logging.v1alpha1.ListLogEntriesResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListLogEntries"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.logging.v1alpha1.ListLogEntriesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.logging.v1alpha1.ListLogEntriesResponse.getDefaultInstance()))
              .setSchemaDescriptor(new LoggingServiceMethodDescriptorSupplier("ListLogEntries"))
              .build();
        }
      }
    }
    return getListLogEntriesMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static LoggingServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<LoggingServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<LoggingServiceStub>() {
        @java.lang.Override
        public LoggingServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new LoggingServiceStub(channel, callOptions);
        }
      };
    return LoggingServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports all types of calls on the service
   */
  public static LoggingServiceBlockingV2Stub newBlockingV2Stub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<LoggingServiceBlockingV2Stub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<LoggingServiceBlockingV2Stub>() {
        @java.lang.Override
        public LoggingServiceBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new LoggingServiceBlockingV2Stub(channel, callOptions);
        }
      };
    return LoggingServiceBlockingV2Stub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static LoggingServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<LoggingServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<LoggingServiceBlockingStub>() {
        @java.lang.Override
        public LoggingServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new LoggingServiceBlockingStub(channel, callOptions);
        }
      };
    return LoggingServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static LoggingServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<LoggingServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<LoggingServiceFutureStub>() {
        @java.lang.Override
        public LoggingServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new LoggingServiceFutureStub(channel, callOptions);
        }
      };
    return LoggingServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * Writes and reads the log entries of a project.
   * The same host also accepts log entries over the OpenTelemetry logs
   * protocol (OTLP) on gRPC, as an alternative to
   * [WriteLogEntries][cbws.logging.v1alpha1.LoggingService.WriteLogEntries].
   * </pre>
   */
  public interface AsyncService {

    /**
     * <pre>
     * Lists the logs of a project that have entries. Requires
     * `logging.cbws.xyz/Log/list` on the project.
     * </pre>
     */
    default void listLogs(cloud.cbws.api.logging.v1alpha1.ListLogsRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.logging.v1alpha1.ListLogsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListLogsMethod(), responseObserver);
    }

    /**
     * <pre>
     * Writes log entries. Requires `logging.cbws.xyz/LogEntry/write` on the
     * project of each entry. Some logs are reserved for CBWS, and writing to
     * them fails with PERMISSION_DENIED.
     * Without
     * [partial_success][cbws.logging.v1alpha1.WriteLogEntriesRequest.partial_success],
     * either every entry is written or none is.
     * </pre>
     */
    default void writeLogEntries(cloud.cbws.api.logging.v1alpha1.WriteLogEntriesRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.logging.v1alpha1.WriteLogEntriesResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getWriteLogEntriesMethod(), responseObserver);
    }

    /**
     * <pre>
     * Lists the log entries of a project or of one log, in time order.
     * Requires `logging.cbws.xyz/LogEntry/list` on the project.
     * Without a time condition in the
     * [filter][cbws.logging.v1alpha1.ListLogEntriesRequest.filter], only the
     * entries of the last hour are listed.
     * </pre>
     */
    default void listLogEntries(cloud.cbws.api.logging.v1alpha1.ListLogEntriesRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.logging.v1alpha1.ListLogEntriesResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListLogEntriesMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service LoggingService.
   * <pre>
   * Writes and reads the log entries of a project.
   * The same host also accepts log entries over the OpenTelemetry logs
   * protocol (OTLP) on gRPC, as an alternative to
   * [WriteLogEntries][cbws.logging.v1alpha1.LoggingService.WriteLogEntries].
   * </pre>
   */
  public static abstract class LoggingServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return LoggingServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service LoggingService.
   * <pre>
   * Writes and reads the log entries of a project.
   * The same host also accepts log entries over the OpenTelemetry logs
   * protocol (OTLP) on gRPC, as an alternative to
   * [WriteLogEntries][cbws.logging.v1alpha1.LoggingService.WriteLogEntries].
   * </pre>
   */
  public static final class LoggingServiceStub
      extends io.grpc.stub.AbstractAsyncStub<LoggingServiceStub> {
    private LoggingServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected LoggingServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new LoggingServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * Lists the logs of a project that have entries. Requires
     * `logging.cbws.xyz/Log/list` on the project.
     * </pre>
     */
    public void listLogs(cloud.cbws.api.logging.v1alpha1.ListLogsRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.logging.v1alpha1.ListLogsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListLogsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Writes log entries. Requires `logging.cbws.xyz/LogEntry/write` on the
     * project of each entry. Some logs are reserved for CBWS, and writing to
     * them fails with PERMISSION_DENIED.
     * Without
     * [partial_success][cbws.logging.v1alpha1.WriteLogEntriesRequest.partial_success],
     * either every entry is written or none is.
     * </pre>
     */
    public void writeLogEntries(cloud.cbws.api.logging.v1alpha1.WriteLogEntriesRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.logging.v1alpha1.WriteLogEntriesResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getWriteLogEntriesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Lists the log entries of a project or of one log, in time order.
     * Requires `logging.cbws.xyz/LogEntry/list` on the project.
     * Without a time condition in the
     * [filter][cbws.logging.v1alpha1.ListLogEntriesRequest.filter], only the
     * entries of the last hour are listed.
     * </pre>
     */
    public void listLogEntries(cloud.cbws.api.logging.v1alpha1.ListLogEntriesRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.logging.v1alpha1.ListLogEntriesResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListLogEntriesMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service LoggingService.
   * <pre>
   * Writes and reads the log entries of a project.
   * The same host also accepts log entries over the OpenTelemetry logs
   * protocol (OTLP) on gRPC, as an alternative to
   * [WriteLogEntries][cbws.logging.v1alpha1.LoggingService.WriteLogEntries].
   * </pre>
   */
  public static final class LoggingServiceBlockingV2Stub
      extends io.grpc.stub.AbstractBlockingStub<LoggingServiceBlockingV2Stub> {
    private LoggingServiceBlockingV2Stub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected LoggingServiceBlockingV2Stub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new LoggingServiceBlockingV2Stub(channel, callOptions);
    }

    /**
     * <pre>
     * Lists the logs of a project that have entries. Requires
     * `logging.cbws.xyz/Log/list` on the project.
     * </pre>
     */
    public cloud.cbws.api.logging.v1alpha1.ListLogsResponse listLogs(cloud.cbws.api.logging.v1alpha1.ListLogsRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getListLogsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Writes log entries. Requires `logging.cbws.xyz/LogEntry/write` on the
     * project of each entry. Some logs are reserved for CBWS, and writing to
     * them fails with PERMISSION_DENIED.
     * Without
     * [partial_success][cbws.logging.v1alpha1.WriteLogEntriesRequest.partial_success],
     * either every entry is written or none is.
     * </pre>
     */
    public cloud.cbws.api.logging.v1alpha1.WriteLogEntriesResponse writeLogEntries(cloud.cbws.api.logging.v1alpha1.WriteLogEntriesRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getWriteLogEntriesMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Lists the log entries of a project or of one log, in time order.
     * Requires `logging.cbws.xyz/LogEntry/list` on the project.
     * Without a time condition in the
     * [filter][cbws.logging.v1alpha1.ListLogEntriesRequest.filter], only the
     * entries of the last hour are listed.
     * </pre>
     */
    public cloud.cbws.api.logging.v1alpha1.ListLogEntriesResponse listLogEntries(cloud.cbws.api.logging.v1alpha1.ListLogEntriesRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getListLogEntriesMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do limited synchronous rpc calls to service LoggingService.
   * <pre>
   * Writes and reads the log entries of a project.
   * The same host also accepts log entries over the OpenTelemetry logs
   * protocol (OTLP) on gRPC, as an alternative to
   * [WriteLogEntries][cbws.logging.v1alpha1.LoggingService.WriteLogEntries].
   * </pre>
   */
  public static final class LoggingServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<LoggingServiceBlockingStub> {
    private LoggingServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected LoggingServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new LoggingServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * Lists the logs of a project that have entries. Requires
     * `logging.cbws.xyz/Log/list` on the project.
     * </pre>
     */
    public cloud.cbws.api.logging.v1alpha1.ListLogsResponse listLogs(cloud.cbws.api.logging.v1alpha1.ListLogsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListLogsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Writes log entries. Requires `logging.cbws.xyz/LogEntry/write` on the
     * project of each entry. Some logs are reserved for CBWS, and writing to
     * them fails with PERMISSION_DENIED.
     * Without
     * [partial_success][cbws.logging.v1alpha1.WriteLogEntriesRequest.partial_success],
     * either every entry is written or none is.
     * </pre>
     */
    public cloud.cbws.api.logging.v1alpha1.WriteLogEntriesResponse writeLogEntries(cloud.cbws.api.logging.v1alpha1.WriteLogEntriesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getWriteLogEntriesMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Lists the log entries of a project or of one log, in time order.
     * Requires `logging.cbws.xyz/LogEntry/list` on the project.
     * Without a time condition in the
     * [filter][cbws.logging.v1alpha1.ListLogEntriesRequest.filter], only the
     * entries of the last hour are listed.
     * </pre>
     */
    public cloud.cbws.api.logging.v1alpha1.ListLogEntriesResponse listLogEntries(cloud.cbws.api.logging.v1alpha1.ListLogEntriesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListLogEntriesMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service LoggingService.
   * <pre>
   * Writes and reads the log entries of a project.
   * The same host also accepts log entries over the OpenTelemetry logs
   * protocol (OTLP) on gRPC, as an alternative to
   * [WriteLogEntries][cbws.logging.v1alpha1.LoggingService.WriteLogEntries].
   * </pre>
   */
  public static final class LoggingServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<LoggingServiceFutureStub> {
    private LoggingServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected LoggingServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new LoggingServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * Lists the logs of a project that have entries. Requires
     * `logging.cbws.xyz/Log/list` on the project.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<cloud.cbws.api.logging.v1alpha1.ListLogsResponse> listLogs(
        cloud.cbws.api.logging.v1alpha1.ListLogsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListLogsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Writes log entries. Requires `logging.cbws.xyz/LogEntry/write` on the
     * project of each entry. Some logs are reserved for CBWS, and writing to
     * them fails with PERMISSION_DENIED.
     * Without
     * [partial_success][cbws.logging.v1alpha1.WriteLogEntriesRequest.partial_success],
     * either every entry is written or none is.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<cloud.cbws.api.logging.v1alpha1.WriteLogEntriesResponse> writeLogEntries(
        cloud.cbws.api.logging.v1alpha1.WriteLogEntriesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getWriteLogEntriesMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Lists the log entries of a project or of one log, in time order.
     * Requires `logging.cbws.xyz/LogEntry/list` on the project.
     * Without a time condition in the
     * [filter][cbws.logging.v1alpha1.ListLogEntriesRequest.filter], only the
     * entries of the last hour are listed.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<cloud.cbws.api.logging.v1alpha1.ListLogEntriesResponse> listLogEntries(
        cloud.cbws.api.logging.v1alpha1.ListLogEntriesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListLogEntriesMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST_LOGS = 0;
  private static final int METHODID_WRITE_LOG_ENTRIES = 1;
  private static final int METHODID_LIST_LOG_ENTRIES = 2;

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
        case METHODID_LIST_LOGS:
          serviceImpl.listLogs((cloud.cbws.api.logging.v1alpha1.ListLogsRequest) request,
              (io.grpc.stub.StreamObserver<cloud.cbws.api.logging.v1alpha1.ListLogsResponse>) responseObserver);
          break;
        case METHODID_WRITE_LOG_ENTRIES:
          serviceImpl.writeLogEntries((cloud.cbws.api.logging.v1alpha1.WriteLogEntriesRequest) request,
              (io.grpc.stub.StreamObserver<cloud.cbws.api.logging.v1alpha1.WriteLogEntriesResponse>) responseObserver);
          break;
        case METHODID_LIST_LOG_ENTRIES:
          serviceImpl.listLogEntries((cloud.cbws.api.logging.v1alpha1.ListLogEntriesRequest) request,
              (io.grpc.stub.StreamObserver<cloud.cbws.api.logging.v1alpha1.ListLogEntriesResponse>) responseObserver);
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
          getListLogsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.logging.v1alpha1.ListLogsRequest,
              cloud.cbws.api.logging.v1alpha1.ListLogsResponse>(
                service, METHODID_LIST_LOGS)))
        .addMethod(
          getWriteLogEntriesMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.logging.v1alpha1.WriteLogEntriesRequest,
              cloud.cbws.api.logging.v1alpha1.WriteLogEntriesResponse>(
                service, METHODID_WRITE_LOG_ENTRIES)))
        .addMethod(
          getListLogEntriesMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.logging.v1alpha1.ListLogEntriesRequest,
              cloud.cbws.api.logging.v1alpha1.ListLogEntriesResponse>(
                service, METHODID_LIST_LOG_ENTRIES)))
        .build();
  }

  private static abstract class LoggingServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    LoggingServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return cloud.cbws.api.logging.v1alpha1.LoggingProto.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("LoggingService");
    }
  }

  private static final class LoggingServiceFileDescriptorSupplier
      extends LoggingServiceBaseDescriptorSupplier {
    LoggingServiceFileDescriptorSupplier() {}
  }

  private static final class LoggingServiceMethodDescriptorSupplier
      extends LoggingServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    LoggingServiceMethodDescriptorSupplier(java.lang.String methodName) {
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
      synchronized (LoggingServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new LoggingServiceFileDescriptorSupplier())
              .addMethod(getListLogsMethod())
              .addMethod(getWriteLogEntriesMethod())
              .addMethod(getListLogEntriesMethod())
              .build();
        }
      }
    }
    return result;
  }
}
