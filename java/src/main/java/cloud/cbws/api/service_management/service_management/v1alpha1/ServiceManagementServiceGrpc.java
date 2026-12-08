package cloud.cbws.api.service_management.service_management.v1alpha1;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * Registration of service definitions: the producer-facing half of Service
 * Management.
 * Service Usage answers "may this project use this service"; this service
 * answers "does this service exist, who produces it, and what does enabling it
 * entail". Its resources are named `services/{service}`, which is the resource
 * the platform's IAM policies for a service are already attached to.
 * </pre>
 */
@io.grpc.stub.annotations.GrpcGenerated
public final class ServiceManagementServiceGrpc {

  private ServiceManagementServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "cbws.service_management.service_management.v1alpha1.ServiceManagementService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.service_management.service_management.v1alpha1.CreateServiceRequest,
      cloud.cbws.api.service_management.service_management.v1alpha1.Service> getCreateServiceMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateService",
      requestType = cloud.cbws.api.service_management.service_management.v1alpha1.CreateServiceRequest.class,
      responseType = cloud.cbws.api.service_management.service_management.v1alpha1.Service.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.service_management.service_management.v1alpha1.CreateServiceRequest,
      cloud.cbws.api.service_management.service_management.v1alpha1.Service> getCreateServiceMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.service_management.service_management.v1alpha1.CreateServiceRequest, cloud.cbws.api.service_management.service_management.v1alpha1.Service> getCreateServiceMethod;
    if ((getCreateServiceMethod = ServiceManagementServiceGrpc.getCreateServiceMethod) == null) {
      synchronized (ServiceManagementServiceGrpc.class) {
        if ((getCreateServiceMethod = ServiceManagementServiceGrpc.getCreateServiceMethod) == null) {
          ServiceManagementServiceGrpc.getCreateServiceMethod = getCreateServiceMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.service_management.service_management.v1alpha1.CreateServiceRequest, cloud.cbws.api.service_management.service_management.v1alpha1.Service>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateService"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.service_management.service_management.v1alpha1.CreateServiceRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.service_management.service_management.v1alpha1.Service.getDefaultInstance()))
              .setSchemaDescriptor(new ServiceManagementServiceMethodDescriptorSupplier("CreateService"))
              .build();
        }
      }
    }
    return getCreateServiceMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.service_management.service_management.v1alpha1.GetServiceRequest,
      cloud.cbws.api.service_management.service_management.v1alpha1.Service> getGetServiceMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetService",
      requestType = cloud.cbws.api.service_management.service_management.v1alpha1.GetServiceRequest.class,
      responseType = cloud.cbws.api.service_management.service_management.v1alpha1.Service.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.service_management.service_management.v1alpha1.GetServiceRequest,
      cloud.cbws.api.service_management.service_management.v1alpha1.Service> getGetServiceMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.service_management.service_management.v1alpha1.GetServiceRequest, cloud.cbws.api.service_management.service_management.v1alpha1.Service> getGetServiceMethod;
    if ((getGetServiceMethod = ServiceManagementServiceGrpc.getGetServiceMethod) == null) {
      synchronized (ServiceManagementServiceGrpc.class) {
        if ((getGetServiceMethod = ServiceManagementServiceGrpc.getGetServiceMethod) == null) {
          ServiceManagementServiceGrpc.getGetServiceMethod = getGetServiceMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.service_management.service_management.v1alpha1.GetServiceRequest, cloud.cbws.api.service_management.service_management.v1alpha1.Service>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetService"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.service_management.service_management.v1alpha1.GetServiceRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.service_management.service_management.v1alpha1.Service.getDefaultInstance()))
              .setSchemaDescriptor(new ServiceManagementServiceMethodDescriptorSupplier("GetService"))
              .build();
        }
      }
    }
    return getGetServiceMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.service_management.service_management.v1alpha1.ListServicesRequest,
      cloud.cbws.api.service_management.service_management.v1alpha1.ListServicesResponse> getListServicesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListServices",
      requestType = cloud.cbws.api.service_management.service_management.v1alpha1.ListServicesRequest.class,
      responseType = cloud.cbws.api.service_management.service_management.v1alpha1.ListServicesResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.service_management.service_management.v1alpha1.ListServicesRequest,
      cloud.cbws.api.service_management.service_management.v1alpha1.ListServicesResponse> getListServicesMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.service_management.service_management.v1alpha1.ListServicesRequest, cloud.cbws.api.service_management.service_management.v1alpha1.ListServicesResponse> getListServicesMethod;
    if ((getListServicesMethod = ServiceManagementServiceGrpc.getListServicesMethod) == null) {
      synchronized (ServiceManagementServiceGrpc.class) {
        if ((getListServicesMethod = ServiceManagementServiceGrpc.getListServicesMethod) == null) {
          ServiceManagementServiceGrpc.getListServicesMethod = getListServicesMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.service_management.service_management.v1alpha1.ListServicesRequest, cloud.cbws.api.service_management.service_management.v1alpha1.ListServicesResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListServices"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.service_management.service_management.v1alpha1.ListServicesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.service_management.service_management.v1alpha1.ListServicesResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ServiceManagementServiceMethodDescriptorSupplier("ListServices"))
              .build();
        }
      }
    }
    return getListServicesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.service_management.service_management.v1alpha1.ListServiceConsumersRequest,
      cloud.cbws.api.service_management.service_management.v1alpha1.ListServiceConsumersResponse> getListServiceConsumersMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListServiceConsumers",
      requestType = cloud.cbws.api.service_management.service_management.v1alpha1.ListServiceConsumersRequest.class,
      responseType = cloud.cbws.api.service_management.service_management.v1alpha1.ListServiceConsumersResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.service_management.service_management.v1alpha1.ListServiceConsumersRequest,
      cloud.cbws.api.service_management.service_management.v1alpha1.ListServiceConsumersResponse> getListServiceConsumersMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.service_management.service_management.v1alpha1.ListServiceConsumersRequest, cloud.cbws.api.service_management.service_management.v1alpha1.ListServiceConsumersResponse> getListServiceConsumersMethod;
    if ((getListServiceConsumersMethod = ServiceManagementServiceGrpc.getListServiceConsumersMethod) == null) {
      synchronized (ServiceManagementServiceGrpc.class) {
        if ((getListServiceConsumersMethod = ServiceManagementServiceGrpc.getListServiceConsumersMethod) == null) {
          ServiceManagementServiceGrpc.getListServiceConsumersMethod = getListServiceConsumersMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.service_management.service_management.v1alpha1.ListServiceConsumersRequest, cloud.cbws.api.service_management.service_management.v1alpha1.ListServiceConsumersResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListServiceConsumers"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.service_management.service_management.v1alpha1.ListServiceConsumersRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.service_management.service_management.v1alpha1.ListServiceConsumersResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ServiceManagementServiceMethodDescriptorSupplier("ListServiceConsumers"))
              .build();
        }
      }
    }
    return getListServiceConsumersMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.service_management.service_management.v1alpha1.UpdateServiceRequest,
      cloud.cbws.api.service_management.service_management.v1alpha1.Service> getUpdateServiceMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateService",
      requestType = cloud.cbws.api.service_management.service_management.v1alpha1.UpdateServiceRequest.class,
      responseType = cloud.cbws.api.service_management.service_management.v1alpha1.Service.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.service_management.service_management.v1alpha1.UpdateServiceRequest,
      cloud.cbws.api.service_management.service_management.v1alpha1.Service> getUpdateServiceMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.service_management.service_management.v1alpha1.UpdateServiceRequest, cloud.cbws.api.service_management.service_management.v1alpha1.Service> getUpdateServiceMethod;
    if ((getUpdateServiceMethod = ServiceManagementServiceGrpc.getUpdateServiceMethod) == null) {
      synchronized (ServiceManagementServiceGrpc.class) {
        if ((getUpdateServiceMethod = ServiceManagementServiceGrpc.getUpdateServiceMethod) == null) {
          ServiceManagementServiceGrpc.getUpdateServiceMethod = getUpdateServiceMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.service_management.service_management.v1alpha1.UpdateServiceRequest, cloud.cbws.api.service_management.service_management.v1alpha1.Service>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateService"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.service_management.service_management.v1alpha1.UpdateServiceRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.service_management.service_management.v1alpha1.Service.getDefaultInstance()))
              .setSchemaDescriptor(new ServiceManagementServiceMethodDescriptorSupplier("UpdateService"))
              .build();
        }
      }
    }
    return getUpdateServiceMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.service_management.service_management.v1alpha1.DeleteServiceRequest,
      com.google.protobuf.Empty> getDeleteServiceMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteService",
      requestType = cloud.cbws.api.service_management.service_management.v1alpha1.DeleteServiceRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.service_management.service_management.v1alpha1.DeleteServiceRequest,
      com.google.protobuf.Empty> getDeleteServiceMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.service_management.service_management.v1alpha1.DeleteServiceRequest, com.google.protobuf.Empty> getDeleteServiceMethod;
    if ((getDeleteServiceMethod = ServiceManagementServiceGrpc.getDeleteServiceMethod) == null) {
      synchronized (ServiceManagementServiceGrpc.class) {
        if ((getDeleteServiceMethod = ServiceManagementServiceGrpc.getDeleteServiceMethod) == null) {
          ServiceManagementServiceGrpc.getDeleteServiceMethod = getDeleteServiceMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.service_management.service_management.v1alpha1.DeleteServiceRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteService"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.service_management.service_management.v1alpha1.DeleteServiceRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new ServiceManagementServiceMethodDescriptorSupplier("DeleteService"))
              .build();
        }
      }
    }
    return getDeleteServiceMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.service_management.service_management.v1alpha1.CreateServiceConfigRequest,
      cloud.cbws.api.service_management.service_management.v1alpha1.ServiceConfig> getCreateServiceConfigMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateServiceConfig",
      requestType = cloud.cbws.api.service_management.service_management.v1alpha1.CreateServiceConfigRequest.class,
      responseType = cloud.cbws.api.service_management.service_management.v1alpha1.ServiceConfig.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.service_management.service_management.v1alpha1.CreateServiceConfigRequest,
      cloud.cbws.api.service_management.service_management.v1alpha1.ServiceConfig> getCreateServiceConfigMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.service_management.service_management.v1alpha1.CreateServiceConfigRequest, cloud.cbws.api.service_management.service_management.v1alpha1.ServiceConfig> getCreateServiceConfigMethod;
    if ((getCreateServiceConfigMethod = ServiceManagementServiceGrpc.getCreateServiceConfigMethod) == null) {
      synchronized (ServiceManagementServiceGrpc.class) {
        if ((getCreateServiceConfigMethod = ServiceManagementServiceGrpc.getCreateServiceConfigMethod) == null) {
          ServiceManagementServiceGrpc.getCreateServiceConfigMethod = getCreateServiceConfigMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.service_management.service_management.v1alpha1.CreateServiceConfigRequest, cloud.cbws.api.service_management.service_management.v1alpha1.ServiceConfig>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateServiceConfig"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.service_management.service_management.v1alpha1.CreateServiceConfigRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.service_management.service_management.v1alpha1.ServiceConfig.getDefaultInstance()))
              .setSchemaDescriptor(new ServiceManagementServiceMethodDescriptorSupplier("CreateServiceConfig"))
              .build();
        }
      }
    }
    return getCreateServiceConfigMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.service_management.service_management.v1alpha1.GetServiceConfigRequest,
      cloud.cbws.api.service_management.service_management.v1alpha1.ServiceConfig> getGetServiceConfigMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetServiceConfig",
      requestType = cloud.cbws.api.service_management.service_management.v1alpha1.GetServiceConfigRequest.class,
      responseType = cloud.cbws.api.service_management.service_management.v1alpha1.ServiceConfig.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.service_management.service_management.v1alpha1.GetServiceConfigRequest,
      cloud.cbws.api.service_management.service_management.v1alpha1.ServiceConfig> getGetServiceConfigMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.service_management.service_management.v1alpha1.GetServiceConfigRequest, cloud.cbws.api.service_management.service_management.v1alpha1.ServiceConfig> getGetServiceConfigMethod;
    if ((getGetServiceConfigMethod = ServiceManagementServiceGrpc.getGetServiceConfigMethod) == null) {
      synchronized (ServiceManagementServiceGrpc.class) {
        if ((getGetServiceConfigMethod = ServiceManagementServiceGrpc.getGetServiceConfigMethod) == null) {
          ServiceManagementServiceGrpc.getGetServiceConfigMethod = getGetServiceConfigMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.service_management.service_management.v1alpha1.GetServiceConfigRequest, cloud.cbws.api.service_management.service_management.v1alpha1.ServiceConfig>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetServiceConfig"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.service_management.service_management.v1alpha1.GetServiceConfigRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.service_management.service_management.v1alpha1.ServiceConfig.getDefaultInstance()))
              .setSchemaDescriptor(new ServiceManagementServiceMethodDescriptorSupplier("GetServiceConfig"))
              .build();
        }
      }
    }
    return getGetServiceConfigMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.service_management.service_management.v1alpha1.ListServiceConfigsRequest,
      cloud.cbws.api.service_management.service_management.v1alpha1.ListServiceConfigsResponse> getListServiceConfigsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListServiceConfigs",
      requestType = cloud.cbws.api.service_management.service_management.v1alpha1.ListServiceConfigsRequest.class,
      responseType = cloud.cbws.api.service_management.service_management.v1alpha1.ListServiceConfigsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.service_management.service_management.v1alpha1.ListServiceConfigsRequest,
      cloud.cbws.api.service_management.service_management.v1alpha1.ListServiceConfigsResponse> getListServiceConfigsMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.service_management.service_management.v1alpha1.ListServiceConfigsRequest, cloud.cbws.api.service_management.service_management.v1alpha1.ListServiceConfigsResponse> getListServiceConfigsMethod;
    if ((getListServiceConfigsMethod = ServiceManagementServiceGrpc.getListServiceConfigsMethod) == null) {
      synchronized (ServiceManagementServiceGrpc.class) {
        if ((getListServiceConfigsMethod = ServiceManagementServiceGrpc.getListServiceConfigsMethod) == null) {
          ServiceManagementServiceGrpc.getListServiceConfigsMethod = getListServiceConfigsMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.service_management.service_management.v1alpha1.ListServiceConfigsRequest, cloud.cbws.api.service_management.service_management.v1alpha1.ListServiceConfigsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListServiceConfigs"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.service_management.service_management.v1alpha1.ListServiceConfigsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.service_management.service_management.v1alpha1.ListServiceConfigsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ServiceManagementServiceMethodDescriptorSupplier("ListServiceConfigs"))
              .build();
        }
      }
    }
    return getListServiceConfigsMethod;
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
    if ((getGetPolicyMethod = ServiceManagementServiceGrpc.getGetPolicyMethod) == null) {
      synchronized (ServiceManagementServiceGrpc.class) {
        if ((getGetPolicyMethod = ServiceManagementServiceGrpc.getGetPolicyMethod) == null) {
          ServiceManagementServiceGrpc.getGetPolicyMethod = getGetPolicyMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.iam.policy.v1alpha1.GetPolicyRequest, cloud.cbws.api.iam.policy.v1alpha1.Policy>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetPolicy"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.iam.policy.v1alpha1.GetPolicyRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.iam.policy.v1alpha1.Policy.getDefaultInstance()))
              .setSchemaDescriptor(new ServiceManagementServiceMethodDescriptorSupplier("GetPolicy"))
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
    if ((getSetPolicyMethod = ServiceManagementServiceGrpc.getSetPolicyMethod) == null) {
      synchronized (ServiceManagementServiceGrpc.class) {
        if ((getSetPolicyMethod = ServiceManagementServiceGrpc.getSetPolicyMethod) == null) {
          ServiceManagementServiceGrpc.getSetPolicyMethod = getSetPolicyMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.iam.policy.v1alpha1.SetPolicyRequest, cloud.cbws.api.iam.policy.v1alpha1.Policy>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SetPolicy"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.iam.policy.v1alpha1.SetPolicyRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.iam.policy.v1alpha1.Policy.getDefaultInstance()))
              .setSchemaDescriptor(new ServiceManagementServiceMethodDescriptorSupplier("SetPolicy"))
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
    if ((getTestPermissionsMethod = ServiceManagementServiceGrpc.getTestPermissionsMethod) == null) {
      synchronized (ServiceManagementServiceGrpc.class) {
        if ((getTestPermissionsMethod = ServiceManagementServiceGrpc.getTestPermissionsMethod) == null) {
          ServiceManagementServiceGrpc.getTestPermissionsMethod = getTestPermissionsMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsRequest, cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "TestPermissions"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ServiceManagementServiceMethodDescriptorSupplier("TestPermissions"))
              .build();
        }
      }
    }
    return getTestPermissionsMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static ServiceManagementServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ServiceManagementServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ServiceManagementServiceStub>() {
        @java.lang.Override
        public ServiceManagementServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ServiceManagementServiceStub(channel, callOptions);
        }
      };
    return ServiceManagementServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports all types of calls on the service
   */
  public static ServiceManagementServiceBlockingV2Stub newBlockingV2Stub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ServiceManagementServiceBlockingV2Stub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ServiceManagementServiceBlockingV2Stub>() {
        @java.lang.Override
        public ServiceManagementServiceBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ServiceManagementServiceBlockingV2Stub(channel, callOptions);
        }
      };
    return ServiceManagementServiceBlockingV2Stub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static ServiceManagementServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ServiceManagementServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ServiceManagementServiceBlockingStub>() {
        @java.lang.Override
        public ServiceManagementServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ServiceManagementServiceBlockingStub(channel, callOptions);
        }
      };
    return ServiceManagementServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static ServiceManagementServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ServiceManagementServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ServiceManagementServiceFutureStub>() {
        @java.lang.Override
        public ServiceManagementServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ServiceManagementServiceFutureStub(channel, callOptions);
        }
      };
    return ServiceManagementServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * Registration of service definitions: the producer-facing half of Service
   * Management.
   * Service Usage answers "may this project use this service"; this service
   * answers "does this service exist, who produces it, and what does enabling it
   * entail". Its resources are named `services/{service}`, which is the resource
   * the platform's IAM policies for a service are already attached to.
   * </pre>
   */
  public interface AsyncService {

    /**
     * <pre>
     * Registers a service. The caller needs the create permission on the
     * producer project, and a name under a reserved suffix additionally needs
     * the reserved-namespace permission on the organization.
     * Creation also makes the service's IAM resource inherit from its producer
     * project, so that whoever administers that project can set the new
     * service's policy. It writes no policy bindings of its own.
     * </pre>
     */
    default void createService(cloud.cbws.api.service_management.service_management.v1alpha1.CreateServiceRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.service_management.service_management.v1alpha1.Service> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateServiceMethod(), responseObserver);
    }

    /**
     * <pre>
     * Returns a service definition. This is producer data: a consumer sees a
     * service through
     * [ServiceUsageService.ListServices][cbws.service_management.service_usage.v1alpha1.ServiceUsageService.ListServices]
     * instead.
     * </pre>
     */
    default void getService(cloud.cbws.api.service_management.service_management.v1alpha1.GetServiceRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.service_management.service_management.v1alpha1.Service> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetServiceMethod(), responseObserver);
    }

    /**
     * <pre>
     * Lists service definitions, optionally limited to one producer project.
     * Deliberately not mounted under `projects/&#42;&#47;services`, which is Service
     * Usage's consumer-facing collection.
     * </pre>
     */
    default void listServices(cloud.cbws.api.service_management.service_management.v1alpha1.ListServicesRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.service_management.service_management.v1alpha1.ListServicesResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListServicesMethod(), responseObserver);
    }

    /**
     * <pre>
     * Lists the projects a service is enabled in, ordered by project.
     * For the service's producer, to act on every project it serves. The
     * caller needs the listConsumers permission on the service.
     * </pre>
     */
    default void listServiceConsumers(cloud.cbws.api.service_management.service_management.v1alpha1.ListServiceConsumersRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.service_management.service_management.v1alpha1.ListServiceConsumersResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListServiceConsumersMethod(), responseObserver);
    }

    /**
     * <pre>
     * Updates a service definition. `service_name`, `producer_project` and
     * `service_agent_domain_label` are immutable; everything else may be
     * changed through the update mask.
     * </pre>
     */
    default void updateService(cloud.cbws.api.service_management.service_management.v1alpha1.UpdateServiceRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.service_management.service_management.v1alpha1.Service> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateServiceMethod(), responseObserver);
    }

    /**
     * <pre>
     * Removes a service definition.
     * Refused while any project still has the service enabled, or while another
     * service declares it as a dependency. The IAM policy and resource are not
     * removed: that is IAM's data and deleting it is a separate, explicit act.
     * </pre>
     */
    default void deleteService(cloud.cbws.api.service_management.service_management.v1alpha1.DeleteServiceRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteServiceMethod(), responseObserver);
    }

    /**
     * <pre>
     * Submits a new service config version: the metrics, metric rules,
     * quota limits, monitored resources and billing a producer declares,
     * plus the service agent and dependency settings that Service also has.
     * The caller needs the manage-config permission on the parent service.
     * A config is meant to be managed as code and applied from the
     * producer's deployment, not written by application code at runtime.
     * Submission is whole-document: the new version replaces the previous
     * version entirely. There is no rollout step, so a submitted version is
     * live immediately. UpdateService also creates a new version when it
     * changes a field that ServiceConfig carries.
     * </pre>
     */
    default void createServiceConfig(cloud.cbws.api.service_management.service_management.v1alpha1.CreateServiceConfigRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.service_management.service_management.v1alpha1.ServiceConfig> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateServiceConfigMethod(), responseObserver);
    }

    /**
     * <pre>
     * Returns a service config version.
     * `name`'s last segment may be the literal `latest` instead of a config
     * id, which resolves to the newest version for that service by
     * `create_time`: the active config.
     * </pre>
     */
    default void getServiceConfig(cloud.cbws.api.service_management.service_management.v1alpha1.GetServiceConfigRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.service_management.service_management.v1alpha1.ServiceConfig> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetServiceConfigMethod(), responseObserver);
    }

    /**
     * <pre>
     * Lists a service's config versions, newest first.
     * </pre>
     */
    default void listServiceConfigs(cloud.cbws.api.service_management.service_management.v1alpha1.ListServiceConfigsRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.service_management.service_management.v1alpha1.ListServiceConfigsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListServiceConfigsMethod(), responseObserver);
    }

    /**
     * <pre>
     * Returns the IAM policy of a service resource.
     * Only service resources are accepted; any other resource is refused.
     * A service has two policies. `services/{service}` names the definition
     * policy: who may administer the definition and who may bind the service
     * into a project. `services/{service}/globalPolicy` names the global
     * policy, which IAM stores as `//{service}/global` and whose bindings every
     * resource of that service inherits, in every consumer's project. The
     * second is a sub-resource rather than a flag so that a truncated or
     * mistyped name fails instead of quietly widening a definition-policy write
     * into a platform-wide one.
     * </pre>
     */
    default void getPolicy(cloud.cbws.api.iam.policy.v1alpha1.GetPolicyRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.iam.policy.v1alpha1.Policy> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetPolicyMethod(), responseObserver);
    }

    /**
     * <pre>
     * Replaces the IAM policy of a service resource. Replaces rather than
     * merges, so the caller has to carry forward the bindings it wants kept.
     * Takes the same two resource shapes as GetPolicy. Replacement is worth
     * more care on the global policy: what is dropped there is not one
     * producer's access but a grant every resource of the service was
     * inheriting.
     * </pre>
     */
    default void setPolicy(cloud.cbws.api.iam.policy.v1alpha1.SetPolicyRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.iam.policy.v1alpha1.Policy> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSetPolicyMethod(), responseObserver);
    }

    /**
     * <pre>
     * Returns which of the given permissions the caller holds on a service
     * resource.
     * </pre>
     */
    default void testPermissions(cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getTestPermissionsMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service ServiceManagementService.
   * <pre>
   * Registration of service definitions: the producer-facing half of Service
   * Management.
   * Service Usage answers "may this project use this service"; this service
   * answers "does this service exist, who produces it, and what does enabling it
   * entail". Its resources are named `services/{service}`, which is the resource
   * the platform's IAM policies for a service are already attached to.
   * </pre>
   */
  public static abstract class ServiceManagementServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return ServiceManagementServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service ServiceManagementService.
   * <pre>
   * Registration of service definitions: the producer-facing half of Service
   * Management.
   * Service Usage answers "may this project use this service"; this service
   * answers "does this service exist, who produces it, and what does enabling it
   * entail". Its resources are named `services/{service}`, which is the resource
   * the platform's IAM policies for a service are already attached to.
   * </pre>
   */
  public static final class ServiceManagementServiceStub
      extends io.grpc.stub.AbstractAsyncStub<ServiceManagementServiceStub> {
    private ServiceManagementServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ServiceManagementServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ServiceManagementServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * Registers a service. The caller needs the create permission on the
     * producer project, and a name under a reserved suffix additionally needs
     * the reserved-namespace permission on the organization.
     * Creation also makes the service's IAM resource inherit from its producer
     * project, so that whoever administers that project can set the new
     * service's policy. It writes no policy bindings of its own.
     * </pre>
     */
    public void createService(cloud.cbws.api.service_management.service_management.v1alpha1.CreateServiceRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.service_management.service_management.v1alpha1.Service> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateServiceMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Returns a service definition. This is producer data: a consumer sees a
     * service through
     * [ServiceUsageService.ListServices][cbws.service_management.service_usage.v1alpha1.ServiceUsageService.ListServices]
     * instead.
     * </pre>
     */
    public void getService(cloud.cbws.api.service_management.service_management.v1alpha1.GetServiceRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.service_management.service_management.v1alpha1.Service> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetServiceMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Lists service definitions, optionally limited to one producer project.
     * Deliberately not mounted under `projects/&#42;&#47;services`, which is Service
     * Usage's consumer-facing collection.
     * </pre>
     */
    public void listServices(cloud.cbws.api.service_management.service_management.v1alpha1.ListServicesRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.service_management.service_management.v1alpha1.ListServicesResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListServicesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Lists the projects a service is enabled in, ordered by project.
     * For the service's producer, to act on every project it serves. The
     * caller needs the listConsumers permission on the service.
     * </pre>
     */
    public void listServiceConsumers(cloud.cbws.api.service_management.service_management.v1alpha1.ListServiceConsumersRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.service_management.service_management.v1alpha1.ListServiceConsumersResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListServiceConsumersMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Updates a service definition. `service_name`, `producer_project` and
     * `service_agent_domain_label` are immutable; everything else may be
     * changed through the update mask.
     * </pre>
     */
    public void updateService(cloud.cbws.api.service_management.service_management.v1alpha1.UpdateServiceRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.service_management.service_management.v1alpha1.Service> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateServiceMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Removes a service definition.
     * Refused while any project still has the service enabled, or while another
     * service declares it as a dependency. The IAM policy and resource are not
     * removed: that is IAM's data and deleting it is a separate, explicit act.
     * </pre>
     */
    public void deleteService(cloud.cbws.api.service_management.service_management.v1alpha1.DeleteServiceRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteServiceMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Submits a new service config version: the metrics, metric rules,
     * quota limits, monitored resources and billing a producer declares,
     * plus the service agent and dependency settings that Service also has.
     * The caller needs the manage-config permission on the parent service.
     * A config is meant to be managed as code and applied from the
     * producer's deployment, not written by application code at runtime.
     * Submission is whole-document: the new version replaces the previous
     * version entirely. There is no rollout step, so a submitted version is
     * live immediately. UpdateService also creates a new version when it
     * changes a field that ServiceConfig carries.
     * </pre>
     */
    public void createServiceConfig(cloud.cbws.api.service_management.service_management.v1alpha1.CreateServiceConfigRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.service_management.service_management.v1alpha1.ServiceConfig> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateServiceConfigMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Returns a service config version.
     * `name`'s last segment may be the literal `latest` instead of a config
     * id, which resolves to the newest version for that service by
     * `create_time`: the active config.
     * </pre>
     */
    public void getServiceConfig(cloud.cbws.api.service_management.service_management.v1alpha1.GetServiceConfigRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.service_management.service_management.v1alpha1.ServiceConfig> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetServiceConfigMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Lists a service's config versions, newest first.
     * </pre>
     */
    public void listServiceConfigs(cloud.cbws.api.service_management.service_management.v1alpha1.ListServiceConfigsRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.service_management.service_management.v1alpha1.ListServiceConfigsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListServiceConfigsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Returns the IAM policy of a service resource.
     * Only service resources are accepted; any other resource is refused.
     * A service has two policies. `services/{service}` names the definition
     * policy: who may administer the definition and who may bind the service
     * into a project. `services/{service}/globalPolicy` names the global
     * policy, which IAM stores as `//{service}/global` and whose bindings every
     * resource of that service inherits, in every consumer's project. The
     * second is a sub-resource rather than a flag so that a truncated or
     * mistyped name fails instead of quietly widening a definition-policy write
     * into a platform-wide one.
     * </pre>
     */
    public void getPolicy(cloud.cbws.api.iam.policy.v1alpha1.GetPolicyRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.iam.policy.v1alpha1.Policy> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetPolicyMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Replaces the IAM policy of a service resource. Replaces rather than
     * merges, so the caller has to carry forward the bindings it wants kept.
     * Takes the same two resource shapes as GetPolicy. Replacement is worth
     * more care on the global policy: what is dropped there is not one
     * producer's access but a grant every resource of the service was
     * inheriting.
     * </pre>
     */
    public void setPolicy(cloud.cbws.api.iam.policy.v1alpha1.SetPolicyRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.iam.policy.v1alpha1.Policy> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSetPolicyMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Returns which of the given permissions the caller holds on a service
     * resource.
     * </pre>
     */
    public void testPermissions(cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getTestPermissionsMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service ServiceManagementService.
   * <pre>
   * Registration of service definitions: the producer-facing half of Service
   * Management.
   * Service Usage answers "may this project use this service"; this service
   * answers "does this service exist, who produces it, and what does enabling it
   * entail". Its resources are named `services/{service}`, which is the resource
   * the platform's IAM policies for a service are already attached to.
   * </pre>
   */
  public static final class ServiceManagementServiceBlockingV2Stub
      extends io.grpc.stub.AbstractBlockingStub<ServiceManagementServiceBlockingV2Stub> {
    private ServiceManagementServiceBlockingV2Stub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ServiceManagementServiceBlockingV2Stub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ServiceManagementServiceBlockingV2Stub(channel, callOptions);
    }

    /**
     * <pre>
     * Registers a service. The caller needs the create permission on the
     * producer project, and a name under a reserved suffix additionally needs
     * the reserved-namespace permission on the organization.
     * Creation also makes the service's IAM resource inherit from its producer
     * project, so that whoever administers that project can set the new
     * service's policy. It writes no policy bindings of its own.
     * </pre>
     */
    public cloud.cbws.api.service_management.service_management.v1alpha1.Service createService(cloud.cbws.api.service_management.service_management.v1alpha1.CreateServiceRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getCreateServiceMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Returns a service definition. This is producer data: a consumer sees a
     * service through
     * [ServiceUsageService.ListServices][cbws.service_management.service_usage.v1alpha1.ServiceUsageService.ListServices]
     * instead.
     * </pre>
     */
    public cloud.cbws.api.service_management.service_management.v1alpha1.Service getService(cloud.cbws.api.service_management.service_management.v1alpha1.GetServiceRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getGetServiceMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Lists service definitions, optionally limited to one producer project.
     * Deliberately not mounted under `projects/&#42;&#47;services`, which is Service
     * Usage's consumer-facing collection.
     * </pre>
     */
    public cloud.cbws.api.service_management.service_management.v1alpha1.ListServicesResponse listServices(cloud.cbws.api.service_management.service_management.v1alpha1.ListServicesRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getListServicesMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Lists the projects a service is enabled in, ordered by project.
     * For the service's producer, to act on every project it serves. The
     * caller needs the listConsumers permission on the service.
     * </pre>
     */
    public cloud.cbws.api.service_management.service_management.v1alpha1.ListServiceConsumersResponse listServiceConsumers(cloud.cbws.api.service_management.service_management.v1alpha1.ListServiceConsumersRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getListServiceConsumersMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Updates a service definition. `service_name`, `producer_project` and
     * `service_agent_domain_label` are immutable; everything else may be
     * changed through the update mask.
     * </pre>
     */
    public cloud.cbws.api.service_management.service_management.v1alpha1.Service updateService(cloud.cbws.api.service_management.service_management.v1alpha1.UpdateServiceRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getUpdateServiceMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Removes a service definition.
     * Refused while any project still has the service enabled, or while another
     * service declares it as a dependency. The IAM policy and resource are not
     * removed: that is IAM's data and deleting it is a separate, explicit act.
     * </pre>
     */
    public com.google.protobuf.Empty deleteService(cloud.cbws.api.service_management.service_management.v1alpha1.DeleteServiceRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getDeleteServiceMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Submits a new service config version: the metrics, metric rules,
     * quota limits, monitored resources and billing a producer declares,
     * plus the service agent and dependency settings that Service also has.
     * The caller needs the manage-config permission on the parent service.
     * A config is meant to be managed as code and applied from the
     * producer's deployment, not written by application code at runtime.
     * Submission is whole-document: the new version replaces the previous
     * version entirely. There is no rollout step, so a submitted version is
     * live immediately. UpdateService also creates a new version when it
     * changes a field that ServiceConfig carries.
     * </pre>
     */
    public cloud.cbws.api.service_management.service_management.v1alpha1.ServiceConfig createServiceConfig(cloud.cbws.api.service_management.service_management.v1alpha1.CreateServiceConfigRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getCreateServiceConfigMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Returns a service config version.
     * `name`'s last segment may be the literal `latest` instead of a config
     * id, which resolves to the newest version for that service by
     * `create_time`: the active config.
     * </pre>
     */
    public cloud.cbws.api.service_management.service_management.v1alpha1.ServiceConfig getServiceConfig(cloud.cbws.api.service_management.service_management.v1alpha1.GetServiceConfigRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getGetServiceConfigMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Lists a service's config versions, newest first.
     * </pre>
     */
    public cloud.cbws.api.service_management.service_management.v1alpha1.ListServiceConfigsResponse listServiceConfigs(cloud.cbws.api.service_management.service_management.v1alpha1.ListServiceConfigsRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getListServiceConfigsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Returns the IAM policy of a service resource.
     * Only service resources are accepted; any other resource is refused.
     * A service has two policies. `services/{service}` names the definition
     * policy: who may administer the definition and who may bind the service
     * into a project. `services/{service}/globalPolicy` names the global
     * policy, which IAM stores as `//{service}/global` and whose bindings every
     * resource of that service inherits, in every consumer's project. The
     * second is a sub-resource rather than a flag so that a truncated or
     * mistyped name fails instead of quietly widening a definition-policy write
     * into a platform-wide one.
     * </pre>
     */
    public cloud.cbws.api.iam.policy.v1alpha1.Policy getPolicy(cloud.cbws.api.iam.policy.v1alpha1.GetPolicyRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getGetPolicyMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Replaces the IAM policy of a service resource. Replaces rather than
     * merges, so the caller has to carry forward the bindings it wants kept.
     * Takes the same two resource shapes as GetPolicy. Replacement is worth
     * more care on the global policy: what is dropped there is not one
     * producer's access but a grant every resource of the service was
     * inheriting.
     * </pre>
     */
    public cloud.cbws.api.iam.policy.v1alpha1.Policy setPolicy(cloud.cbws.api.iam.policy.v1alpha1.SetPolicyRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getSetPolicyMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Returns which of the given permissions the caller holds on a service
     * resource.
     * </pre>
     */
    public cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsResponse testPermissions(cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getTestPermissionsMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do limited synchronous rpc calls to service ServiceManagementService.
   * <pre>
   * Registration of service definitions: the producer-facing half of Service
   * Management.
   * Service Usage answers "may this project use this service"; this service
   * answers "does this service exist, who produces it, and what does enabling it
   * entail". Its resources are named `services/{service}`, which is the resource
   * the platform's IAM policies for a service are already attached to.
   * </pre>
   */
  public static final class ServiceManagementServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<ServiceManagementServiceBlockingStub> {
    private ServiceManagementServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ServiceManagementServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ServiceManagementServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * Registers a service. The caller needs the create permission on the
     * producer project, and a name under a reserved suffix additionally needs
     * the reserved-namespace permission on the organization.
     * Creation also makes the service's IAM resource inherit from its producer
     * project, so that whoever administers that project can set the new
     * service's policy. It writes no policy bindings of its own.
     * </pre>
     */
    public cloud.cbws.api.service_management.service_management.v1alpha1.Service createService(cloud.cbws.api.service_management.service_management.v1alpha1.CreateServiceRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateServiceMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Returns a service definition. This is producer data: a consumer sees a
     * service through
     * [ServiceUsageService.ListServices][cbws.service_management.service_usage.v1alpha1.ServiceUsageService.ListServices]
     * instead.
     * </pre>
     */
    public cloud.cbws.api.service_management.service_management.v1alpha1.Service getService(cloud.cbws.api.service_management.service_management.v1alpha1.GetServiceRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetServiceMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Lists service definitions, optionally limited to one producer project.
     * Deliberately not mounted under `projects/&#42;&#47;services`, which is Service
     * Usage's consumer-facing collection.
     * </pre>
     */
    public cloud.cbws.api.service_management.service_management.v1alpha1.ListServicesResponse listServices(cloud.cbws.api.service_management.service_management.v1alpha1.ListServicesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListServicesMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Lists the projects a service is enabled in, ordered by project.
     * For the service's producer, to act on every project it serves. The
     * caller needs the listConsumers permission on the service.
     * </pre>
     */
    public cloud.cbws.api.service_management.service_management.v1alpha1.ListServiceConsumersResponse listServiceConsumers(cloud.cbws.api.service_management.service_management.v1alpha1.ListServiceConsumersRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListServiceConsumersMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Updates a service definition. `service_name`, `producer_project` and
     * `service_agent_domain_label` are immutable; everything else may be
     * changed through the update mask.
     * </pre>
     */
    public cloud.cbws.api.service_management.service_management.v1alpha1.Service updateService(cloud.cbws.api.service_management.service_management.v1alpha1.UpdateServiceRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateServiceMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Removes a service definition.
     * Refused while any project still has the service enabled, or while another
     * service declares it as a dependency. The IAM policy and resource are not
     * removed: that is IAM's data and deleting it is a separate, explicit act.
     * </pre>
     */
    public com.google.protobuf.Empty deleteService(cloud.cbws.api.service_management.service_management.v1alpha1.DeleteServiceRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteServiceMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Submits a new service config version: the metrics, metric rules,
     * quota limits, monitored resources and billing a producer declares,
     * plus the service agent and dependency settings that Service also has.
     * The caller needs the manage-config permission on the parent service.
     * A config is meant to be managed as code and applied from the
     * producer's deployment, not written by application code at runtime.
     * Submission is whole-document: the new version replaces the previous
     * version entirely. There is no rollout step, so a submitted version is
     * live immediately. UpdateService also creates a new version when it
     * changes a field that ServiceConfig carries.
     * </pre>
     */
    public cloud.cbws.api.service_management.service_management.v1alpha1.ServiceConfig createServiceConfig(cloud.cbws.api.service_management.service_management.v1alpha1.CreateServiceConfigRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateServiceConfigMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Returns a service config version.
     * `name`'s last segment may be the literal `latest` instead of a config
     * id, which resolves to the newest version for that service by
     * `create_time`: the active config.
     * </pre>
     */
    public cloud.cbws.api.service_management.service_management.v1alpha1.ServiceConfig getServiceConfig(cloud.cbws.api.service_management.service_management.v1alpha1.GetServiceConfigRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetServiceConfigMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Lists a service's config versions, newest first.
     * </pre>
     */
    public cloud.cbws.api.service_management.service_management.v1alpha1.ListServiceConfigsResponse listServiceConfigs(cloud.cbws.api.service_management.service_management.v1alpha1.ListServiceConfigsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListServiceConfigsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Returns the IAM policy of a service resource.
     * Only service resources are accepted; any other resource is refused.
     * A service has two policies. `services/{service}` names the definition
     * policy: who may administer the definition and who may bind the service
     * into a project. `services/{service}/globalPolicy` names the global
     * policy, which IAM stores as `//{service}/global` and whose bindings every
     * resource of that service inherits, in every consumer's project. The
     * second is a sub-resource rather than a flag so that a truncated or
     * mistyped name fails instead of quietly widening a definition-policy write
     * into a platform-wide one.
     * </pre>
     */
    public cloud.cbws.api.iam.policy.v1alpha1.Policy getPolicy(cloud.cbws.api.iam.policy.v1alpha1.GetPolicyRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetPolicyMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Replaces the IAM policy of a service resource. Replaces rather than
     * merges, so the caller has to carry forward the bindings it wants kept.
     * Takes the same two resource shapes as GetPolicy. Replacement is worth
     * more care on the global policy: what is dropped there is not one
     * producer's access but a grant every resource of the service was
     * inheriting.
     * </pre>
     */
    public cloud.cbws.api.iam.policy.v1alpha1.Policy setPolicy(cloud.cbws.api.iam.policy.v1alpha1.SetPolicyRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSetPolicyMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Returns which of the given permissions the caller holds on a service
     * resource.
     * </pre>
     */
    public cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsResponse testPermissions(cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getTestPermissionsMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service ServiceManagementService.
   * <pre>
   * Registration of service definitions: the producer-facing half of Service
   * Management.
   * Service Usage answers "may this project use this service"; this service
   * answers "does this service exist, who produces it, and what does enabling it
   * entail". Its resources are named `services/{service}`, which is the resource
   * the platform's IAM policies for a service are already attached to.
   * </pre>
   */
  public static final class ServiceManagementServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<ServiceManagementServiceFutureStub> {
    private ServiceManagementServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ServiceManagementServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ServiceManagementServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * Registers a service. The caller needs the create permission on the
     * producer project, and a name under a reserved suffix additionally needs
     * the reserved-namespace permission on the organization.
     * Creation also makes the service's IAM resource inherit from its producer
     * project, so that whoever administers that project can set the new
     * service's policy. It writes no policy bindings of its own.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<cloud.cbws.api.service_management.service_management.v1alpha1.Service> createService(
        cloud.cbws.api.service_management.service_management.v1alpha1.CreateServiceRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateServiceMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Returns a service definition. This is producer data: a consumer sees a
     * service through
     * [ServiceUsageService.ListServices][cbws.service_management.service_usage.v1alpha1.ServiceUsageService.ListServices]
     * instead.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<cloud.cbws.api.service_management.service_management.v1alpha1.Service> getService(
        cloud.cbws.api.service_management.service_management.v1alpha1.GetServiceRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetServiceMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Lists service definitions, optionally limited to one producer project.
     * Deliberately not mounted under `projects/&#42;&#47;services`, which is Service
     * Usage's consumer-facing collection.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<cloud.cbws.api.service_management.service_management.v1alpha1.ListServicesResponse> listServices(
        cloud.cbws.api.service_management.service_management.v1alpha1.ListServicesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListServicesMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Lists the projects a service is enabled in, ordered by project.
     * For the service's producer, to act on every project it serves. The
     * caller needs the listConsumers permission on the service.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<cloud.cbws.api.service_management.service_management.v1alpha1.ListServiceConsumersResponse> listServiceConsumers(
        cloud.cbws.api.service_management.service_management.v1alpha1.ListServiceConsumersRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListServiceConsumersMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Updates a service definition. `service_name`, `producer_project` and
     * `service_agent_domain_label` are immutable; everything else may be
     * changed through the update mask.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<cloud.cbws.api.service_management.service_management.v1alpha1.Service> updateService(
        cloud.cbws.api.service_management.service_management.v1alpha1.UpdateServiceRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateServiceMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Removes a service definition.
     * Refused while any project still has the service enabled, or while another
     * service declares it as a dependency. The IAM policy and resource are not
     * removed: that is IAM's data and deleting it is a separate, explicit act.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> deleteService(
        cloud.cbws.api.service_management.service_management.v1alpha1.DeleteServiceRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteServiceMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Submits a new service config version: the metrics, metric rules,
     * quota limits, monitored resources and billing a producer declares,
     * plus the service agent and dependency settings that Service also has.
     * The caller needs the manage-config permission on the parent service.
     * A config is meant to be managed as code and applied from the
     * producer's deployment, not written by application code at runtime.
     * Submission is whole-document: the new version replaces the previous
     * version entirely. There is no rollout step, so a submitted version is
     * live immediately. UpdateService also creates a new version when it
     * changes a field that ServiceConfig carries.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<cloud.cbws.api.service_management.service_management.v1alpha1.ServiceConfig> createServiceConfig(
        cloud.cbws.api.service_management.service_management.v1alpha1.CreateServiceConfigRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateServiceConfigMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Returns a service config version.
     * `name`'s last segment may be the literal `latest` instead of a config
     * id, which resolves to the newest version for that service by
     * `create_time`: the active config.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<cloud.cbws.api.service_management.service_management.v1alpha1.ServiceConfig> getServiceConfig(
        cloud.cbws.api.service_management.service_management.v1alpha1.GetServiceConfigRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetServiceConfigMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Lists a service's config versions, newest first.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<cloud.cbws.api.service_management.service_management.v1alpha1.ListServiceConfigsResponse> listServiceConfigs(
        cloud.cbws.api.service_management.service_management.v1alpha1.ListServiceConfigsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListServiceConfigsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Returns the IAM policy of a service resource.
     * Only service resources are accepted; any other resource is refused.
     * A service has two policies. `services/{service}` names the definition
     * policy: who may administer the definition and who may bind the service
     * into a project. `services/{service}/globalPolicy` names the global
     * policy, which IAM stores as `//{service}/global` and whose bindings every
     * resource of that service inherits, in every consumer's project. The
     * second is a sub-resource rather than a flag so that a truncated or
     * mistyped name fails instead of quietly widening a definition-policy write
     * into a platform-wide one.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<cloud.cbws.api.iam.policy.v1alpha1.Policy> getPolicy(
        cloud.cbws.api.iam.policy.v1alpha1.GetPolicyRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetPolicyMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Replaces the IAM policy of a service resource. Replaces rather than
     * merges, so the caller has to carry forward the bindings it wants kept.
     * Takes the same two resource shapes as GetPolicy. Replacement is worth
     * more care on the global policy: what is dropped there is not one
     * producer's access but a grant every resource of the service was
     * inheriting.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<cloud.cbws.api.iam.policy.v1alpha1.Policy> setPolicy(
        cloud.cbws.api.iam.policy.v1alpha1.SetPolicyRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSetPolicyMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Returns which of the given permissions the caller holds on a service
     * resource.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsResponse> testPermissions(
        cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getTestPermissionsMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_CREATE_SERVICE = 0;
  private static final int METHODID_GET_SERVICE = 1;
  private static final int METHODID_LIST_SERVICES = 2;
  private static final int METHODID_LIST_SERVICE_CONSUMERS = 3;
  private static final int METHODID_UPDATE_SERVICE = 4;
  private static final int METHODID_DELETE_SERVICE = 5;
  private static final int METHODID_CREATE_SERVICE_CONFIG = 6;
  private static final int METHODID_GET_SERVICE_CONFIG = 7;
  private static final int METHODID_LIST_SERVICE_CONFIGS = 8;
  private static final int METHODID_GET_POLICY = 9;
  private static final int METHODID_SET_POLICY = 10;
  private static final int METHODID_TEST_PERMISSIONS = 11;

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
        case METHODID_CREATE_SERVICE:
          serviceImpl.createService((cloud.cbws.api.service_management.service_management.v1alpha1.CreateServiceRequest) request,
              (io.grpc.stub.StreamObserver<cloud.cbws.api.service_management.service_management.v1alpha1.Service>) responseObserver);
          break;
        case METHODID_GET_SERVICE:
          serviceImpl.getService((cloud.cbws.api.service_management.service_management.v1alpha1.GetServiceRequest) request,
              (io.grpc.stub.StreamObserver<cloud.cbws.api.service_management.service_management.v1alpha1.Service>) responseObserver);
          break;
        case METHODID_LIST_SERVICES:
          serviceImpl.listServices((cloud.cbws.api.service_management.service_management.v1alpha1.ListServicesRequest) request,
              (io.grpc.stub.StreamObserver<cloud.cbws.api.service_management.service_management.v1alpha1.ListServicesResponse>) responseObserver);
          break;
        case METHODID_LIST_SERVICE_CONSUMERS:
          serviceImpl.listServiceConsumers((cloud.cbws.api.service_management.service_management.v1alpha1.ListServiceConsumersRequest) request,
              (io.grpc.stub.StreamObserver<cloud.cbws.api.service_management.service_management.v1alpha1.ListServiceConsumersResponse>) responseObserver);
          break;
        case METHODID_UPDATE_SERVICE:
          serviceImpl.updateService((cloud.cbws.api.service_management.service_management.v1alpha1.UpdateServiceRequest) request,
              (io.grpc.stub.StreamObserver<cloud.cbws.api.service_management.service_management.v1alpha1.Service>) responseObserver);
          break;
        case METHODID_DELETE_SERVICE:
          serviceImpl.deleteService((cloud.cbws.api.service_management.service_management.v1alpha1.DeleteServiceRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_CREATE_SERVICE_CONFIG:
          serviceImpl.createServiceConfig((cloud.cbws.api.service_management.service_management.v1alpha1.CreateServiceConfigRequest) request,
              (io.grpc.stub.StreamObserver<cloud.cbws.api.service_management.service_management.v1alpha1.ServiceConfig>) responseObserver);
          break;
        case METHODID_GET_SERVICE_CONFIG:
          serviceImpl.getServiceConfig((cloud.cbws.api.service_management.service_management.v1alpha1.GetServiceConfigRequest) request,
              (io.grpc.stub.StreamObserver<cloud.cbws.api.service_management.service_management.v1alpha1.ServiceConfig>) responseObserver);
          break;
        case METHODID_LIST_SERVICE_CONFIGS:
          serviceImpl.listServiceConfigs((cloud.cbws.api.service_management.service_management.v1alpha1.ListServiceConfigsRequest) request,
              (io.grpc.stub.StreamObserver<cloud.cbws.api.service_management.service_management.v1alpha1.ListServiceConfigsResponse>) responseObserver);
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
          getCreateServiceMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.service_management.service_management.v1alpha1.CreateServiceRequest,
              cloud.cbws.api.service_management.service_management.v1alpha1.Service>(
                service, METHODID_CREATE_SERVICE)))
        .addMethod(
          getGetServiceMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.service_management.service_management.v1alpha1.GetServiceRequest,
              cloud.cbws.api.service_management.service_management.v1alpha1.Service>(
                service, METHODID_GET_SERVICE)))
        .addMethod(
          getListServicesMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.service_management.service_management.v1alpha1.ListServicesRequest,
              cloud.cbws.api.service_management.service_management.v1alpha1.ListServicesResponse>(
                service, METHODID_LIST_SERVICES)))
        .addMethod(
          getListServiceConsumersMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.service_management.service_management.v1alpha1.ListServiceConsumersRequest,
              cloud.cbws.api.service_management.service_management.v1alpha1.ListServiceConsumersResponse>(
                service, METHODID_LIST_SERVICE_CONSUMERS)))
        .addMethod(
          getUpdateServiceMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.service_management.service_management.v1alpha1.UpdateServiceRequest,
              cloud.cbws.api.service_management.service_management.v1alpha1.Service>(
                service, METHODID_UPDATE_SERVICE)))
        .addMethod(
          getDeleteServiceMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.service_management.service_management.v1alpha1.DeleteServiceRequest,
              com.google.protobuf.Empty>(
                service, METHODID_DELETE_SERVICE)))
        .addMethod(
          getCreateServiceConfigMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.service_management.service_management.v1alpha1.CreateServiceConfigRequest,
              cloud.cbws.api.service_management.service_management.v1alpha1.ServiceConfig>(
                service, METHODID_CREATE_SERVICE_CONFIG)))
        .addMethod(
          getGetServiceConfigMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.service_management.service_management.v1alpha1.GetServiceConfigRequest,
              cloud.cbws.api.service_management.service_management.v1alpha1.ServiceConfig>(
                service, METHODID_GET_SERVICE_CONFIG)))
        .addMethod(
          getListServiceConfigsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.service_management.service_management.v1alpha1.ListServiceConfigsRequest,
              cloud.cbws.api.service_management.service_management.v1alpha1.ListServiceConfigsResponse>(
                service, METHODID_LIST_SERVICE_CONFIGS)))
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

  private static abstract class ServiceManagementServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    ServiceManagementServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return cloud.cbws.api.service_management.service_management.v1alpha1.ServiceManagementProto.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("ServiceManagementService");
    }
  }

  private static final class ServiceManagementServiceFileDescriptorSupplier
      extends ServiceManagementServiceBaseDescriptorSupplier {
    ServiceManagementServiceFileDescriptorSupplier() {}
  }

  private static final class ServiceManagementServiceMethodDescriptorSupplier
      extends ServiceManagementServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    ServiceManagementServiceMethodDescriptorSupplier(java.lang.String methodName) {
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
      synchronized (ServiceManagementServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new ServiceManagementServiceFileDescriptorSupplier())
              .addMethod(getCreateServiceMethod())
              .addMethod(getGetServiceMethod())
              .addMethod(getListServicesMethod())
              .addMethod(getListServiceConsumersMethod())
              .addMethod(getUpdateServiceMethod())
              .addMethod(getDeleteServiceMethod())
              .addMethod(getCreateServiceConfigMethod())
              .addMethod(getGetServiceConfigMethod())
              .addMethod(getListServiceConfigsMethod())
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
