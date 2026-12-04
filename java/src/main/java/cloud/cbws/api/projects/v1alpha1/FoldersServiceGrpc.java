package cloud.cbws.api.projects.v1alpha1;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * Manages folders, which group projects and other folders inside an
 * organization, and their IAM policies.
 * Folders nest up to ten levels below an organization, and a parent holds at
 * most 300 folders directly.
 * </pre>
 */
@io.grpc.stub.annotations.GrpcGenerated
public final class FoldersServiceGrpc {

  private FoldersServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "cbws.projects.v1alpha1.FoldersService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.projects.v1alpha1.CreateFolderRequest,
      cloud.cbws.api.projects.v1alpha1.Folder> getCreateFolderMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateFolder",
      requestType = cloud.cbws.api.projects.v1alpha1.CreateFolderRequest.class,
      responseType = cloud.cbws.api.projects.v1alpha1.Folder.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.projects.v1alpha1.CreateFolderRequest,
      cloud.cbws.api.projects.v1alpha1.Folder> getCreateFolderMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.projects.v1alpha1.CreateFolderRequest, cloud.cbws.api.projects.v1alpha1.Folder> getCreateFolderMethod;
    if ((getCreateFolderMethod = FoldersServiceGrpc.getCreateFolderMethod) == null) {
      synchronized (FoldersServiceGrpc.class) {
        if ((getCreateFolderMethod = FoldersServiceGrpc.getCreateFolderMethod) == null) {
          FoldersServiceGrpc.getCreateFolderMethod = getCreateFolderMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.projects.v1alpha1.CreateFolderRequest, cloud.cbws.api.projects.v1alpha1.Folder>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateFolder"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.projects.v1alpha1.CreateFolderRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.projects.v1alpha1.Folder.getDefaultInstance()))
              .setSchemaDescriptor(new FoldersServiceMethodDescriptorSupplier("CreateFolder"))
              .build();
        }
      }
    }
    return getCreateFolderMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.projects.v1alpha1.ListFoldersRequest,
      cloud.cbws.api.projects.v1alpha1.ListFoldersResponse> getListFoldersMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListFolders",
      requestType = cloud.cbws.api.projects.v1alpha1.ListFoldersRequest.class,
      responseType = cloud.cbws.api.projects.v1alpha1.ListFoldersResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.projects.v1alpha1.ListFoldersRequest,
      cloud.cbws.api.projects.v1alpha1.ListFoldersResponse> getListFoldersMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.projects.v1alpha1.ListFoldersRequest, cloud.cbws.api.projects.v1alpha1.ListFoldersResponse> getListFoldersMethod;
    if ((getListFoldersMethod = FoldersServiceGrpc.getListFoldersMethod) == null) {
      synchronized (FoldersServiceGrpc.class) {
        if ((getListFoldersMethod = FoldersServiceGrpc.getListFoldersMethod) == null) {
          FoldersServiceGrpc.getListFoldersMethod = getListFoldersMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.projects.v1alpha1.ListFoldersRequest, cloud.cbws.api.projects.v1alpha1.ListFoldersResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListFolders"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.projects.v1alpha1.ListFoldersRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.projects.v1alpha1.ListFoldersResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FoldersServiceMethodDescriptorSupplier("ListFolders"))
              .build();
        }
      }
    }
    return getListFoldersMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.projects.v1alpha1.GetFolderRequest,
      cloud.cbws.api.projects.v1alpha1.Folder> getGetFolderMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetFolder",
      requestType = cloud.cbws.api.projects.v1alpha1.GetFolderRequest.class,
      responseType = cloud.cbws.api.projects.v1alpha1.Folder.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.projects.v1alpha1.GetFolderRequest,
      cloud.cbws.api.projects.v1alpha1.Folder> getGetFolderMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.projects.v1alpha1.GetFolderRequest, cloud.cbws.api.projects.v1alpha1.Folder> getGetFolderMethod;
    if ((getGetFolderMethod = FoldersServiceGrpc.getGetFolderMethod) == null) {
      synchronized (FoldersServiceGrpc.class) {
        if ((getGetFolderMethod = FoldersServiceGrpc.getGetFolderMethod) == null) {
          FoldersServiceGrpc.getGetFolderMethod = getGetFolderMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.projects.v1alpha1.GetFolderRequest, cloud.cbws.api.projects.v1alpha1.Folder>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetFolder"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.projects.v1alpha1.GetFolderRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.projects.v1alpha1.Folder.getDefaultInstance()))
              .setSchemaDescriptor(new FoldersServiceMethodDescriptorSupplier("GetFolder"))
              .build();
        }
      }
    }
    return getGetFolderMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.projects.v1alpha1.UpdateFolderRequest,
      cloud.cbws.api.projects.v1alpha1.Folder> getUpdateFolderMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateFolder",
      requestType = cloud.cbws.api.projects.v1alpha1.UpdateFolderRequest.class,
      responseType = cloud.cbws.api.projects.v1alpha1.Folder.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.projects.v1alpha1.UpdateFolderRequest,
      cloud.cbws.api.projects.v1alpha1.Folder> getUpdateFolderMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.projects.v1alpha1.UpdateFolderRequest, cloud.cbws.api.projects.v1alpha1.Folder> getUpdateFolderMethod;
    if ((getUpdateFolderMethod = FoldersServiceGrpc.getUpdateFolderMethod) == null) {
      synchronized (FoldersServiceGrpc.class) {
        if ((getUpdateFolderMethod = FoldersServiceGrpc.getUpdateFolderMethod) == null) {
          FoldersServiceGrpc.getUpdateFolderMethod = getUpdateFolderMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.projects.v1alpha1.UpdateFolderRequest, cloud.cbws.api.projects.v1alpha1.Folder>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateFolder"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.projects.v1alpha1.UpdateFolderRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.projects.v1alpha1.Folder.getDefaultInstance()))
              .setSchemaDescriptor(new FoldersServiceMethodDescriptorSupplier("UpdateFolder"))
              .build();
        }
      }
    }
    return getUpdateFolderMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.projects.v1alpha1.MoveFolderRequest,
      com.google.longrunning.Operation> getMoveFolderMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "MoveFolder",
      requestType = cloud.cbws.api.projects.v1alpha1.MoveFolderRequest.class,
      responseType = com.google.longrunning.Operation.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.projects.v1alpha1.MoveFolderRequest,
      com.google.longrunning.Operation> getMoveFolderMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.projects.v1alpha1.MoveFolderRequest, com.google.longrunning.Operation> getMoveFolderMethod;
    if ((getMoveFolderMethod = FoldersServiceGrpc.getMoveFolderMethod) == null) {
      synchronized (FoldersServiceGrpc.class) {
        if ((getMoveFolderMethod = FoldersServiceGrpc.getMoveFolderMethod) == null) {
          FoldersServiceGrpc.getMoveFolderMethod = getMoveFolderMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.projects.v1alpha1.MoveFolderRequest, com.google.longrunning.Operation>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "MoveFolder"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.projects.v1alpha1.MoveFolderRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.longrunning.Operation.getDefaultInstance()))
              .setSchemaDescriptor(new FoldersServiceMethodDescriptorSupplier("MoveFolder"))
              .build();
        }
      }
    }
    return getMoveFolderMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.projects.v1alpha1.DeleteFolderRequest,
      com.google.longrunning.Operation> getDeleteFolderMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteFolder",
      requestType = cloud.cbws.api.projects.v1alpha1.DeleteFolderRequest.class,
      responseType = com.google.longrunning.Operation.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.projects.v1alpha1.DeleteFolderRequest,
      com.google.longrunning.Operation> getDeleteFolderMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.projects.v1alpha1.DeleteFolderRequest, com.google.longrunning.Operation> getDeleteFolderMethod;
    if ((getDeleteFolderMethod = FoldersServiceGrpc.getDeleteFolderMethod) == null) {
      synchronized (FoldersServiceGrpc.class) {
        if ((getDeleteFolderMethod = FoldersServiceGrpc.getDeleteFolderMethod) == null) {
          FoldersServiceGrpc.getDeleteFolderMethod = getDeleteFolderMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.projects.v1alpha1.DeleteFolderRequest, com.google.longrunning.Operation>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteFolder"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.projects.v1alpha1.DeleteFolderRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.longrunning.Operation.getDefaultInstance()))
              .setSchemaDescriptor(new FoldersServiceMethodDescriptorSupplier("DeleteFolder"))
              .build();
        }
      }
    }
    return getDeleteFolderMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.iam.policy.v1alpha1.GetPolicyRequest,
      cloud.cbws.api.iam.policy.v1alpha1.Policy> getGetPolicyMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetPolicy",
      requestType = cloud.cbws.api.iam.policy.v1alpha1.GetPolicyRequest.class,
      responseType = cloud.cbws.api.iam.policy.v1alpha1.Policy.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.iam.policy.v1alpha1.GetPolicyRequest,
      cloud.cbws.api.iam.policy.v1alpha1.Policy> getGetPolicyMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.iam.policy.v1alpha1.GetPolicyRequest, cloud.cbws.api.iam.policy.v1alpha1.Policy> getGetPolicyMethod;
    if ((getGetPolicyMethod = FoldersServiceGrpc.getGetPolicyMethod) == null) {
      synchronized (FoldersServiceGrpc.class) {
        if ((getGetPolicyMethod = FoldersServiceGrpc.getGetPolicyMethod) == null) {
          FoldersServiceGrpc.getGetPolicyMethod = getGetPolicyMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.iam.policy.v1alpha1.GetPolicyRequest, cloud.cbws.api.iam.policy.v1alpha1.Policy>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetPolicy"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.iam.policy.v1alpha1.GetPolicyRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.iam.policy.v1alpha1.Policy.getDefaultInstance()))
              .setSchemaDescriptor(new FoldersServiceMethodDescriptorSupplier("GetPolicy"))
              .build();
        }
      }
    }
    return getGetPolicyMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.iam.policy.v1alpha1.SetPolicyRequest,
      cloud.cbws.api.iam.policy.v1alpha1.Policy> getSetPolicyMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SetPolicy",
      requestType = cloud.cbws.api.iam.policy.v1alpha1.SetPolicyRequest.class,
      responseType = cloud.cbws.api.iam.policy.v1alpha1.Policy.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.iam.policy.v1alpha1.SetPolicyRequest,
      cloud.cbws.api.iam.policy.v1alpha1.Policy> getSetPolicyMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.iam.policy.v1alpha1.SetPolicyRequest, cloud.cbws.api.iam.policy.v1alpha1.Policy> getSetPolicyMethod;
    if ((getSetPolicyMethod = FoldersServiceGrpc.getSetPolicyMethod) == null) {
      synchronized (FoldersServiceGrpc.class) {
        if ((getSetPolicyMethod = FoldersServiceGrpc.getSetPolicyMethod) == null) {
          FoldersServiceGrpc.getSetPolicyMethod = getSetPolicyMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.iam.policy.v1alpha1.SetPolicyRequest, cloud.cbws.api.iam.policy.v1alpha1.Policy>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SetPolicy"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.iam.policy.v1alpha1.SetPolicyRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.iam.policy.v1alpha1.Policy.getDefaultInstance()))
              .setSchemaDescriptor(new FoldersServiceMethodDescriptorSupplier("SetPolicy"))
              .build();
        }
      }
    }
    return getSetPolicyMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsRequest,
      cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsResponse> getTestPermissionsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "TestPermissions",
      requestType = cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsRequest.class,
      responseType = cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsRequest,
      cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsResponse> getTestPermissionsMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsRequest, cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsResponse> getTestPermissionsMethod;
    if ((getTestPermissionsMethod = FoldersServiceGrpc.getTestPermissionsMethod) == null) {
      synchronized (FoldersServiceGrpc.class) {
        if ((getTestPermissionsMethod = FoldersServiceGrpc.getTestPermissionsMethod) == null) {
          FoldersServiceGrpc.getTestPermissionsMethod = getTestPermissionsMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsRequest, cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "TestPermissions"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FoldersServiceMethodDescriptorSupplier("TestPermissions"))
              .build();
        }
      }
    }
    return getTestPermissionsMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static FoldersServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<FoldersServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<FoldersServiceStub>() {
        @java.lang.Override
        public FoldersServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new FoldersServiceStub(channel, callOptions);
        }
      };
    return FoldersServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports all types of calls on the service
   */
  public static FoldersServiceBlockingV2Stub newBlockingV2Stub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<FoldersServiceBlockingV2Stub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<FoldersServiceBlockingV2Stub>() {
        @java.lang.Override
        public FoldersServiceBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new FoldersServiceBlockingV2Stub(channel, callOptions);
        }
      };
    return FoldersServiceBlockingV2Stub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static FoldersServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<FoldersServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<FoldersServiceBlockingStub>() {
        @java.lang.Override
        public FoldersServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new FoldersServiceBlockingStub(channel, callOptions);
        }
      };
    return FoldersServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static FoldersServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<FoldersServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<FoldersServiceFutureStub>() {
        @java.lang.Override
        public FoldersServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new FoldersServiceFutureStub(channel, callOptions);
        }
      };
    return FoldersServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * Manages folders, which group projects and other folders inside an
   * organization, and their IAM policies.
   * Folders nest up to ten levels below an organization, and a parent holds at
   * most 300 folders directly.
   * </pre>
   */
  public interface AsyncService {

    /**
     * <pre>
     * Creates a folder and returns it. Requires
     * `projects.cbws.xyz/Folder/create` on the parent organization or folder.
     * A display name already used by a sibling fails with ALREADY_EXISTS. A
     * folder that would be nested deeper than ten levels, or a parent that
     * already holds 300 folders, fails with FAILED_PRECONDITION.
     * </pre>
     */
    default void createFolder(cloud.cbws.api.projects.v1alpha1.CreateFolderRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.projects.v1alpha1.Folder> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateFolderMethod(), responseObserver);
    }

    /**
     * <pre>
     * Lists the folders directly below an organization or a folder. Requires
     * `projects.cbws.xyz/Folder/list` on the parent.
     * </pre>
     */
    default void listFolders(cloud.cbws.api.projects.v1alpha1.ListFoldersRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.projects.v1alpha1.ListFoldersResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListFoldersMethod(), responseObserver);
    }

    /**
     * <pre>
     * Gets a folder. Requires `projects.cbws.xyz/Folder/get` on the folder.
     * </pre>
     */
    default void getFolder(cloud.cbws.api.projects.v1alpha1.GetFolderRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.projects.v1alpha1.Folder> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetFolderMethod(), responseObserver);
    }

    /**
     * <pre>
     * Updates a folder and returns it. Requires
     * `projects.cbws.xyz/Folder/update` on the folder. Only the display name
     * can be changed; the parent changes with
     * [MoveFolder][cbws.projects.v1alpha1.FoldersService.MoveFolder].
     * </pre>
     */
    default void updateFolder(cloud.cbws.api.projects.v1alpha1.UpdateFolderRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.projects.v1alpha1.Folder> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateFolderMethod(), responseObserver);
    }

    /**
     * <pre>
     * Moves a folder, with everything inside it, below another organization
     * or folder in the same organization.
     * Requires `projects.cbws.xyz/Folder/move` on the folder and
     * `projects.cbws.xyz/Folder/create` on the destination. Moving a folder
     * changes the policies everything inside it inherits, which is why both
     * ends are checked. A move below the folder itself or one of its
     * descendants fails with INVALID_ARGUMENT.
     * </pre>
     */
    default void moveFolder(cloud.cbws.api.projects.v1alpha1.MoveFolderRequest request,
        io.grpc.stub.StreamObserver<com.google.longrunning.Operation> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getMoveFolderMethod(), responseObserver);
    }

    /**
     * <pre>
     * Deletes a folder. Requires `projects.cbws.xyz/Folder/delete` on the
     * folder.
     * A folder that still holds a folder or a project cannot be deleted: the
     * call fails with FAILED_PRECONDITION.
     * </pre>
     */
    default void deleteFolder(cloud.cbws.api.projects.v1alpha1.DeleteFolderRequest request,
        io.grpc.stub.StreamObserver<com.google.longrunning.Operation> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteFolderMethod(), responseObserver);
    }

    /**
     * <pre>
     * Gets the IAM policy of a folder. Requires
     * `projects.cbws.xyz/Folder/getIAMPolicy` on the folder. The `resource`
     * is the folder's resource name, such as `folders/{folder}`.
     * </pre>
     */
    default void getPolicy(cloud.cbws.api.iam.policy.v1alpha1.GetPolicyRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.iam.policy.v1alpha1.Policy> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetPolicyMethod(), responseObserver);
    }

    /**
     * <pre>
     * Replaces the IAM policy of a folder. Requires
     * `projects.cbws.xyz/Folder/setIAMPolicy` on the folder. The policy
     * applies to every folder and project inside it.
     * </pre>
     */
    default void setPolicy(cloud.cbws.api.iam.policy.v1alpha1.SetPolicyRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.iam.policy.v1alpha1.Policy> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSetPolicyMethod(), responseObserver);
    }

    /**
     * <pre>
     * Returns which of the given permissions the caller has on a folder.
     * </pre>
     */
    default void testPermissions(cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getTestPermissionsMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service FoldersService.
   * <pre>
   * Manages folders, which group projects and other folders inside an
   * organization, and their IAM policies.
   * Folders nest up to ten levels below an organization, and a parent holds at
   * most 300 folders directly.
   * </pre>
   */
  public static abstract class FoldersServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return FoldersServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service FoldersService.
   * <pre>
   * Manages folders, which group projects and other folders inside an
   * organization, and their IAM policies.
   * Folders nest up to ten levels below an organization, and a parent holds at
   * most 300 folders directly.
   * </pre>
   */
  public static final class FoldersServiceStub
      extends io.grpc.stub.AbstractAsyncStub<FoldersServiceStub> {
    private FoldersServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected FoldersServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new FoldersServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * Creates a folder and returns it. Requires
     * `projects.cbws.xyz/Folder/create` on the parent organization or folder.
     * A display name already used by a sibling fails with ALREADY_EXISTS. A
     * folder that would be nested deeper than ten levels, or a parent that
     * already holds 300 folders, fails with FAILED_PRECONDITION.
     * </pre>
     */
    public void createFolder(cloud.cbws.api.projects.v1alpha1.CreateFolderRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.projects.v1alpha1.Folder> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateFolderMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Lists the folders directly below an organization or a folder. Requires
     * `projects.cbws.xyz/Folder/list` on the parent.
     * </pre>
     */
    public void listFolders(cloud.cbws.api.projects.v1alpha1.ListFoldersRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.projects.v1alpha1.ListFoldersResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListFoldersMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Gets a folder. Requires `projects.cbws.xyz/Folder/get` on the folder.
     * </pre>
     */
    public void getFolder(cloud.cbws.api.projects.v1alpha1.GetFolderRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.projects.v1alpha1.Folder> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetFolderMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Updates a folder and returns it. Requires
     * `projects.cbws.xyz/Folder/update` on the folder. Only the display name
     * can be changed; the parent changes with
     * [MoveFolder][cbws.projects.v1alpha1.FoldersService.MoveFolder].
     * </pre>
     */
    public void updateFolder(cloud.cbws.api.projects.v1alpha1.UpdateFolderRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.projects.v1alpha1.Folder> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateFolderMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Moves a folder, with everything inside it, below another organization
     * or folder in the same organization.
     * Requires `projects.cbws.xyz/Folder/move` on the folder and
     * `projects.cbws.xyz/Folder/create` on the destination. Moving a folder
     * changes the policies everything inside it inherits, which is why both
     * ends are checked. A move below the folder itself or one of its
     * descendants fails with INVALID_ARGUMENT.
     * </pre>
     */
    public void moveFolder(cloud.cbws.api.projects.v1alpha1.MoveFolderRequest request,
        io.grpc.stub.StreamObserver<com.google.longrunning.Operation> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getMoveFolderMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Deletes a folder. Requires `projects.cbws.xyz/Folder/delete` on the
     * folder.
     * A folder that still holds a folder or a project cannot be deleted: the
     * call fails with FAILED_PRECONDITION.
     * </pre>
     */
    public void deleteFolder(cloud.cbws.api.projects.v1alpha1.DeleteFolderRequest request,
        io.grpc.stub.StreamObserver<com.google.longrunning.Operation> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteFolderMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Gets the IAM policy of a folder. Requires
     * `projects.cbws.xyz/Folder/getIAMPolicy` on the folder. The `resource`
     * is the folder's resource name, such as `folders/{folder}`.
     * </pre>
     */
    public void getPolicy(cloud.cbws.api.iam.policy.v1alpha1.GetPolicyRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.iam.policy.v1alpha1.Policy> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetPolicyMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Replaces the IAM policy of a folder. Requires
     * `projects.cbws.xyz/Folder/setIAMPolicy` on the folder. The policy
     * applies to every folder and project inside it.
     * </pre>
     */
    public void setPolicy(cloud.cbws.api.iam.policy.v1alpha1.SetPolicyRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.iam.policy.v1alpha1.Policy> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSetPolicyMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Returns which of the given permissions the caller has on a folder.
     * </pre>
     */
    public void testPermissions(cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getTestPermissionsMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service FoldersService.
   * <pre>
   * Manages folders, which group projects and other folders inside an
   * organization, and their IAM policies.
   * Folders nest up to ten levels below an organization, and a parent holds at
   * most 300 folders directly.
   * </pre>
   */
  public static final class FoldersServiceBlockingV2Stub
      extends io.grpc.stub.AbstractBlockingStub<FoldersServiceBlockingV2Stub> {
    private FoldersServiceBlockingV2Stub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected FoldersServiceBlockingV2Stub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new FoldersServiceBlockingV2Stub(channel, callOptions);
    }

    /**
     * <pre>
     * Creates a folder and returns it. Requires
     * `projects.cbws.xyz/Folder/create` on the parent organization or folder.
     * A display name already used by a sibling fails with ALREADY_EXISTS. A
     * folder that would be nested deeper than ten levels, or a parent that
     * already holds 300 folders, fails with FAILED_PRECONDITION.
     * </pre>
     */
    public cloud.cbws.api.projects.v1alpha1.Folder createFolder(cloud.cbws.api.projects.v1alpha1.CreateFolderRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getCreateFolderMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Lists the folders directly below an organization or a folder. Requires
     * `projects.cbws.xyz/Folder/list` on the parent.
     * </pre>
     */
    public cloud.cbws.api.projects.v1alpha1.ListFoldersResponse listFolders(cloud.cbws.api.projects.v1alpha1.ListFoldersRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getListFoldersMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Gets a folder. Requires `projects.cbws.xyz/Folder/get` on the folder.
     * </pre>
     */
    public cloud.cbws.api.projects.v1alpha1.Folder getFolder(cloud.cbws.api.projects.v1alpha1.GetFolderRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getGetFolderMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Updates a folder and returns it. Requires
     * `projects.cbws.xyz/Folder/update` on the folder. Only the display name
     * can be changed; the parent changes with
     * [MoveFolder][cbws.projects.v1alpha1.FoldersService.MoveFolder].
     * </pre>
     */
    public cloud.cbws.api.projects.v1alpha1.Folder updateFolder(cloud.cbws.api.projects.v1alpha1.UpdateFolderRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getUpdateFolderMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Moves a folder, with everything inside it, below another organization
     * or folder in the same organization.
     * Requires `projects.cbws.xyz/Folder/move` on the folder and
     * `projects.cbws.xyz/Folder/create` on the destination. Moving a folder
     * changes the policies everything inside it inherits, which is why both
     * ends are checked. A move below the folder itself or one of its
     * descendants fails with INVALID_ARGUMENT.
     * </pre>
     */
    public com.google.longrunning.Operation moveFolder(cloud.cbws.api.projects.v1alpha1.MoveFolderRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getMoveFolderMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Deletes a folder. Requires `projects.cbws.xyz/Folder/delete` on the
     * folder.
     * A folder that still holds a folder or a project cannot be deleted: the
     * call fails with FAILED_PRECONDITION.
     * </pre>
     */
    public com.google.longrunning.Operation deleteFolder(cloud.cbws.api.projects.v1alpha1.DeleteFolderRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getDeleteFolderMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Gets the IAM policy of a folder. Requires
     * `projects.cbws.xyz/Folder/getIAMPolicy` on the folder. The `resource`
     * is the folder's resource name, such as `folders/{folder}`.
     * </pre>
     */
    public cloud.cbws.api.iam.policy.v1alpha1.Policy getPolicy(cloud.cbws.api.iam.policy.v1alpha1.GetPolicyRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getGetPolicyMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Replaces the IAM policy of a folder. Requires
     * `projects.cbws.xyz/Folder/setIAMPolicy` on the folder. The policy
     * applies to every folder and project inside it.
     * </pre>
     */
    public cloud.cbws.api.iam.policy.v1alpha1.Policy setPolicy(cloud.cbws.api.iam.policy.v1alpha1.SetPolicyRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getSetPolicyMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Returns which of the given permissions the caller has on a folder.
     * </pre>
     */
    public cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsResponse testPermissions(cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getTestPermissionsMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do limited synchronous rpc calls to service FoldersService.
   * <pre>
   * Manages folders, which group projects and other folders inside an
   * organization, and their IAM policies.
   * Folders nest up to ten levels below an organization, and a parent holds at
   * most 300 folders directly.
   * </pre>
   */
  public static final class FoldersServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<FoldersServiceBlockingStub> {
    private FoldersServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected FoldersServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new FoldersServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * Creates a folder and returns it. Requires
     * `projects.cbws.xyz/Folder/create` on the parent organization or folder.
     * A display name already used by a sibling fails with ALREADY_EXISTS. A
     * folder that would be nested deeper than ten levels, or a parent that
     * already holds 300 folders, fails with FAILED_PRECONDITION.
     * </pre>
     */
    public cloud.cbws.api.projects.v1alpha1.Folder createFolder(cloud.cbws.api.projects.v1alpha1.CreateFolderRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateFolderMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Lists the folders directly below an organization or a folder. Requires
     * `projects.cbws.xyz/Folder/list` on the parent.
     * </pre>
     */
    public cloud.cbws.api.projects.v1alpha1.ListFoldersResponse listFolders(cloud.cbws.api.projects.v1alpha1.ListFoldersRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListFoldersMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Gets a folder. Requires `projects.cbws.xyz/Folder/get` on the folder.
     * </pre>
     */
    public cloud.cbws.api.projects.v1alpha1.Folder getFolder(cloud.cbws.api.projects.v1alpha1.GetFolderRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetFolderMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Updates a folder and returns it. Requires
     * `projects.cbws.xyz/Folder/update` on the folder. Only the display name
     * can be changed; the parent changes with
     * [MoveFolder][cbws.projects.v1alpha1.FoldersService.MoveFolder].
     * </pre>
     */
    public cloud.cbws.api.projects.v1alpha1.Folder updateFolder(cloud.cbws.api.projects.v1alpha1.UpdateFolderRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateFolderMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Moves a folder, with everything inside it, below another organization
     * or folder in the same organization.
     * Requires `projects.cbws.xyz/Folder/move` on the folder and
     * `projects.cbws.xyz/Folder/create` on the destination. Moving a folder
     * changes the policies everything inside it inherits, which is why both
     * ends are checked. A move below the folder itself or one of its
     * descendants fails with INVALID_ARGUMENT.
     * </pre>
     */
    public com.google.longrunning.Operation moveFolder(cloud.cbws.api.projects.v1alpha1.MoveFolderRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getMoveFolderMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Deletes a folder. Requires `projects.cbws.xyz/Folder/delete` on the
     * folder.
     * A folder that still holds a folder or a project cannot be deleted: the
     * call fails with FAILED_PRECONDITION.
     * </pre>
     */
    public com.google.longrunning.Operation deleteFolder(cloud.cbws.api.projects.v1alpha1.DeleteFolderRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteFolderMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Gets the IAM policy of a folder. Requires
     * `projects.cbws.xyz/Folder/getIAMPolicy` on the folder. The `resource`
     * is the folder's resource name, such as `folders/{folder}`.
     * </pre>
     */
    public cloud.cbws.api.iam.policy.v1alpha1.Policy getPolicy(cloud.cbws.api.iam.policy.v1alpha1.GetPolicyRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetPolicyMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Replaces the IAM policy of a folder. Requires
     * `projects.cbws.xyz/Folder/setIAMPolicy` on the folder. The policy
     * applies to every folder and project inside it.
     * </pre>
     */
    public cloud.cbws.api.iam.policy.v1alpha1.Policy setPolicy(cloud.cbws.api.iam.policy.v1alpha1.SetPolicyRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSetPolicyMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Returns which of the given permissions the caller has on a folder.
     * </pre>
     */
    public cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsResponse testPermissions(cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getTestPermissionsMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service FoldersService.
   * <pre>
   * Manages folders, which group projects and other folders inside an
   * organization, and their IAM policies.
   * Folders nest up to ten levels below an organization, and a parent holds at
   * most 300 folders directly.
   * </pre>
   */
  public static final class FoldersServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<FoldersServiceFutureStub> {
    private FoldersServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected FoldersServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new FoldersServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * Creates a folder and returns it. Requires
     * `projects.cbws.xyz/Folder/create` on the parent organization or folder.
     * A display name already used by a sibling fails with ALREADY_EXISTS. A
     * folder that would be nested deeper than ten levels, or a parent that
     * already holds 300 folders, fails with FAILED_PRECONDITION.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<cloud.cbws.api.projects.v1alpha1.Folder> createFolder(
        cloud.cbws.api.projects.v1alpha1.CreateFolderRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateFolderMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Lists the folders directly below an organization or a folder. Requires
     * `projects.cbws.xyz/Folder/list` on the parent.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<cloud.cbws.api.projects.v1alpha1.ListFoldersResponse> listFolders(
        cloud.cbws.api.projects.v1alpha1.ListFoldersRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListFoldersMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Gets a folder. Requires `projects.cbws.xyz/Folder/get` on the folder.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<cloud.cbws.api.projects.v1alpha1.Folder> getFolder(
        cloud.cbws.api.projects.v1alpha1.GetFolderRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetFolderMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Updates a folder and returns it. Requires
     * `projects.cbws.xyz/Folder/update` on the folder. Only the display name
     * can be changed; the parent changes with
     * [MoveFolder][cbws.projects.v1alpha1.FoldersService.MoveFolder].
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<cloud.cbws.api.projects.v1alpha1.Folder> updateFolder(
        cloud.cbws.api.projects.v1alpha1.UpdateFolderRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateFolderMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Moves a folder, with everything inside it, below another organization
     * or folder in the same organization.
     * Requires `projects.cbws.xyz/Folder/move` on the folder and
     * `projects.cbws.xyz/Folder/create` on the destination. Moving a folder
     * changes the policies everything inside it inherits, which is why both
     * ends are checked. A move below the folder itself or one of its
     * descendants fails with INVALID_ARGUMENT.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.longrunning.Operation> moveFolder(
        cloud.cbws.api.projects.v1alpha1.MoveFolderRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getMoveFolderMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Deletes a folder. Requires `projects.cbws.xyz/Folder/delete` on the
     * folder.
     * A folder that still holds a folder or a project cannot be deleted: the
     * call fails with FAILED_PRECONDITION.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.longrunning.Operation> deleteFolder(
        cloud.cbws.api.projects.v1alpha1.DeleteFolderRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteFolderMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Gets the IAM policy of a folder. Requires
     * `projects.cbws.xyz/Folder/getIAMPolicy` on the folder. The `resource`
     * is the folder's resource name, such as `folders/{folder}`.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<cloud.cbws.api.iam.policy.v1alpha1.Policy> getPolicy(
        cloud.cbws.api.iam.policy.v1alpha1.GetPolicyRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetPolicyMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Replaces the IAM policy of a folder. Requires
     * `projects.cbws.xyz/Folder/setIAMPolicy` on the folder. The policy
     * applies to every folder and project inside it.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<cloud.cbws.api.iam.policy.v1alpha1.Policy> setPolicy(
        cloud.cbws.api.iam.policy.v1alpha1.SetPolicyRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSetPolicyMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Returns which of the given permissions the caller has on a folder.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsResponse> testPermissions(
        cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getTestPermissionsMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_CREATE_FOLDER = 0;
  private static final int METHODID_LIST_FOLDERS = 1;
  private static final int METHODID_GET_FOLDER = 2;
  private static final int METHODID_UPDATE_FOLDER = 3;
  private static final int METHODID_MOVE_FOLDER = 4;
  private static final int METHODID_DELETE_FOLDER = 5;
  private static final int METHODID_GET_POLICY = 6;
  private static final int METHODID_SET_POLICY = 7;
  private static final int METHODID_TEST_PERMISSIONS = 8;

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
        case METHODID_CREATE_FOLDER:
          serviceImpl.createFolder((cloud.cbws.api.projects.v1alpha1.CreateFolderRequest) request,
              (io.grpc.stub.StreamObserver<cloud.cbws.api.projects.v1alpha1.Folder>) responseObserver);
          break;
        case METHODID_LIST_FOLDERS:
          serviceImpl.listFolders((cloud.cbws.api.projects.v1alpha1.ListFoldersRequest) request,
              (io.grpc.stub.StreamObserver<cloud.cbws.api.projects.v1alpha1.ListFoldersResponse>) responseObserver);
          break;
        case METHODID_GET_FOLDER:
          serviceImpl.getFolder((cloud.cbws.api.projects.v1alpha1.GetFolderRequest) request,
              (io.grpc.stub.StreamObserver<cloud.cbws.api.projects.v1alpha1.Folder>) responseObserver);
          break;
        case METHODID_UPDATE_FOLDER:
          serviceImpl.updateFolder((cloud.cbws.api.projects.v1alpha1.UpdateFolderRequest) request,
              (io.grpc.stub.StreamObserver<cloud.cbws.api.projects.v1alpha1.Folder>) responseObserver);
          break;
        case METHODID_MOVE_FOLDER:
          serviceImpl.moveFolder((cloud.cbws.api.projects.v1alpha1.MoveFolderRequest) request,
              (io.grpc.stub.StreamObserver<com.google.longrunning.Operation>) responseObserver);
          break;
        case METHODID_DELETE_FOLDER:
          serviceImpl.deleteFolder((cloud.cbws.api.projects.v1alpha1.DeleteFolderRequest) request,
              (io.grpc.stub.StreamObserver<com.google.longrunning.Operation>) responseObserver);
          break;
        case METHODID_GET_POLICY:
          serviceImpl.getPolicy((cloud.cbws.api.iam.policy.v1alpha1.GetPolicyRequest) request,
              (io.grpc.stub.StreamObserver<cloud.cbws.api.iam.policy.v1alpha1.Policy>) responseObserver);
          break;
        case METHODID_SET_POLICY:
          serviceImpl.setPolicy((cloud.cbws.api.iam.policy.v1alpha1.SetPolicyRequest) request,
              (io.grpc.stub.StreamObserver<cloud.cbws.api.iam.policy.v1alpha1.Policy>) responseObserver);
          break;
        case METHODID_TEST_PERMISSIONS:
          serviceImpl.testPermissions((cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsRequest) request,
              (io.grpc.stub.StreamObserver<cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsResponse>) responseObserver);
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
          getCreateFolderMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.projects.v1alpha1.CreateFolderRequest,
              cloud.cbws.api.projects.v1alpha1.Folder>(
                service, METHODID_CREATE_FOLDER)))
        .addMethod(
          getListFoldersMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.projects.v1alpha1.ListFoldersRequest,
              cloud.cbws.api.projects.v1alpha1.ListFoldersResponse>(
                service, METHODID_LIST_FOLDERS)))
        .addMethod(
          getGetFolderMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.projects.v1alpha1.GetFolderRequest,
              cloud.cbws.api.projects.v1alpha1.Folder>(
                service, METHODID_GET_FOLDER)))
        .addMethod(
          getUpdateFolderMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.projects.v1alpha1.UpdateFolderRequest,
              cloud.cbws.api.projects.v1alpha1.Folder>(
                service, METHODID_UPDATE_FOLDER)))
        .addMethod(
          getMoveFolderMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.projects.v1alpha1.MoveFolderRequest,
              com.google.longrunning.Operation>(
                service, METHODID_MOVE_FOLDER)))
        .addMethod(
          getDeleteFolderMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.projects.v1alpha1.DeleteFolderRequest,
              com.google.longrunning.Operation>(
                service, METHODID_DELETE_FOLDER)))
        .addMethod(
          getGetPolicyMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.iam.policy.v1alpha1.GetPolicyRequest,
              cloud.cbws.api.iam.policy.v1alpha1.Policy>(
                service, METHODID_GET_POLICY)))
        .addMethod(
          getSetPolicyMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.iam.policy.v1alpha1.SetPolicyRequest,
              cloud.cbws.api.iam.policy.v1alpha1.Policy>(
                service, METHODID_SET_POLICY)))
        .addMethod(
          getTestPermissionsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsRequest,
              cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsResponse>(
                service, METHODID_TEST_PERMISSIONS)))
        .build();
  }

  private static abstract class FoldersServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    FoldersServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return cloud.cbws.api.projects.v1alpha1.FoldersProto.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("FoldersService");
    }
  }

  private static final class FoldersServiceFileDescriptorSupplier
      extends FoldersServiceBaseDescriptorSupplier {
    FoldersServiceFileDescriptorSupplier() {}
  }

  private static final class FoldersServiceMethodDescriptorSupplier
      extends FoldersServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    FoldersServiceMethodDescriptorSupplier(java.lang.String methodName) {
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
      synchronized (FoldersServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new FoldersServiceFileDescriptorSupplier())
              .addMethod(getCreateFolderMethod())
              .addMethod(getListFoldersMethod())
              .addMethod(getGetFolderMethod())
              .addMethod(getUpdateFolderMethod())
              .addMethod(getMoveFolderMethod())
              .addMethod(getDeleteFolderMethod())
              .addMethod(getGetPolicyMethod())
              .addMethod(getSetPolicyMethod())
              .addMethod(getTestPermissionsMethod())
              .build();
        }
      }
    }
    return result;
  }
}
