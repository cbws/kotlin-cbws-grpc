package cloud.cbws.api.logging.v1alpha1

import cloud.cbws.api.logging.v1alpha1.LoggingServiceGrpc.getServiceDescriptor
import io.grpc.CallOptions
import io.grpc.CallOptions.DEFAULT
import io.grpc.Channel
import io.grpc.Metadata
import io.grpc.MethodDescriptor
import io.grpc.ServerServiceDefinition
import io.grpc.ServerServiceDefinition.builder
import io.grpc.ServiceDescriptor
import io.grpc.Status.UNIMPLEMENTED
import io.grpc.StatusException
import io.grpc.kotlin.AbstractCoroutineServerImpl
import io.grpc.kotlin.AbstractCoroutineStub
import io.grpc.kotlin.ClientCalls.unaryRpc
import io.grpc.kotlin.ServerCalls.unaryServerMethodDefinition
import io.grpc.kotlin.StubFor
import kotlin.String
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.EmptyCoroutineContext
import kotlin.jvm.JvmOverloads
import kotlin.jvm.JvmStatic

/**
 * Holder for Kotlin coroutine-based client and server APIs for cbws.logging.v1alpha1.LoggingService.
 */
public object LoggingServiceGrpcKt {
  public const val SERVICE_NAME: String = LoggingServiceGrpc.SERVICE_NAME

  @JvmStatic
  public val serviceDescriptor: ServiceDescriptor
    get() = getServiceDescriptor()

  public val listLogsMethod: MethodDescriptor<ListLogsRequest, ListLogsResponse>
    @JvmStatic
    get() = LoggingServiceGrpc.getListLogsMethod()

  public val writeLogEntriesMethod:
      MethodDescriptor<WriteLogEntriesRequest, WriteLogEntriesResponse>
    @JvmStatic
    get() = LoggingServiceGrpc.getWriteLogEntriesMethod()

  public val listLogEntriesMethod: MethodDescriptor<ListLogEntriesRequest, ListLogEntriesResponse>
    @JvmStatic
    get() = LoggingServiceGrpc.getListLogEntriesMethod()

  /**
   * A stub for issuing RPCs to a(n) cbws.logging.v1alpha1.LoggingService service as suspending coroutines.
   */
  @StubFor(LoggingServiceGrpc::class)
  public class LoggingServiceCoroutineStub @JvmOverloads constructor(
    channel: Channel,
    callOptions: CallOptions = DEFAULT,
  ) : AbstractCoroutineStub<LoggingServiceCoroutineStub>(channel, callOptions) {
    override fun build(channel: Channel, callOptions: CallOptions): LoggingServiceCoroutineStub = LoggingServiceCoroutineStub(channel, callOptions)

    /**
     * Executes this RPC and returns the response message, suspending until the RPC completes
     * with [`Status.OK`][io.grpc.Status].  If the RPC completes with another status, a corresponding
     * [StatusException] is thrown.  If this coroutine is cancelled, the RPC is also cancelled
     * with the corresponding exception as a cause.
     *
     * @param request The request message to send to the server.
     *
     * @param headers Metadata to attach to the request.  Most users will not need this.
     *
     * @return The single response from the server.
     */
    public suspend fun listLogs(request: ListLogsRequest, headers: Metadata = Metadata()): ListLogsResponse = unaryRpc(
      channel,
      LoggingServiceGrpc.getListLogsMethod(),
      request,
      callOptions,
      headers
    )

    /**
     * Executes this RPC and returns the response message, suspending until the RPC completes
     * with [`Status.OK`][io.grpc.Status].  If the RPC completes with another status, a corresponding
     * [StatusException] is thrown.  If this coroutine is cancelled, the RPC is also cancelled
     * with the corresponding exception as a cause.
     *
     * @param request The request message to send to the server.
     *
     * @param headers Metadata to attach to the request.  Most users will not need this.
     *
     * @return The single response from the server.
     */
    public suspend fun writeLogEntries(request: WriteLogEntriesRequest, headers: Metadata = Metadata()): WriteLogEntriesResponse = unaryRpc(
      channel,
      LoggingServiceGrpc.getWriteLogEntriesMethod(),
      request,
      callOptions,
      headers
    )

    /**
     * Executes this RPC and returns the response message, suspending until the RPC completes
     * with [`Status.OK`][io.grpc.Status].  If the RPC completes with another status, a corresponding
     * [StatusException] is thrown.  If this coroutine is cancelled, the RPC is also cancelled
     * with the corresponding exception as a cause.
     *
     * @param request The request message to send to the server.
     *
     * @param headers Metadata to attach to the request.  Most users will not need this.
     *
     * @return The single response from the server.
     */
    public suspend fun listLogEntries(request: ListLogEntriesRequest, headers: Metadata = Metadata()): ListLogEntriesResponse = unaryRpc(
      channel,
      LoggingServiceGrpc.getListLogEntriesMethod(),
      request,
      callOptions,
      headers
    )
  }

  /**
   * Skeletal implementation of the cbws.logging.v1alpha1.LoggingService service based on Kotlin coroutines.
   */
  public abstract class LoggingServiceCoroutineImplBase(
    coroutineContext: CoroutineContext = EmptyCoroutineContext,
  ) : AbstractCoroutineServerImpl(coroutineContext) {
    /**
     * Returns the response to an RPC for cbws.logging.v1alpha1.LoggingService.ListLogs.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun listLogs(request: ListLogsRequest): ListLogsResponse = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.logging.v1alpha1.LoggingService.ListLogs is unimplemented"))

    /**
     * Returns the response to an RPC for cbws.logging.v1alpha1.LoggingService.WriteLogEntries.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun writeLogEntries(request: WriteLogEntriesRequest): WriteLogEntriesResponse = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.logging.v1alpha1.LoggingService.WriteLogEntries is unimplemented"))

    /**
     * Returns the response to an RPC for cbws.logging.v1alpha1.LoggingService.ListLogEntries.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun listLogEntries(request: ListLogEntriesRequest): ListLogEntriesResponse = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.logging.v1alpha1.LoggingService.ListLogEntries is unimplemented"))

    final override fun bindService(): ServerServiceDefinition = builder(getServiceDescriptor())
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = LoggingServiceGrpc.getListLogsMethod(),
      implementation = ::listLogs
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = LoggingServiceGrpc.getWriteLogEntriesMethod(),
      implementation = ::writeLogEntries
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = LoggingServiceGrpc.getListLogEntriesMethod(),
      implementation = ::listLogEntries
    )).build()
  }
}
