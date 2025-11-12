import Details from "@/components/details";
import Home from "@/components/home";
import { ParamList } from "@/types/paramList";
import { createNativeStackNavigator } from "@react-navigation/native-stack";

export default function RootLayout() {
  const Stack = createNativeStackNavigator<ParamList>();
  return (
    <Stack.Navigator>
      <Stack.Screen
        name="Home"
        component={Home} />
      <Stack.Screen
        name="Details"
        component={Details}

      >

      </Stack.Screen>
    </Stack.Navigator>
  );
}
